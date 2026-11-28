# 🏨 Hotel Management App: Booking Backend

An Airbnb-style hotel booking backend built with **Spring Boot 3, Spring Security, Spring Data JPA and PostgreSQL**. Hotel managers list hotels, rooms and per-day inventory. Guests search by city and dates, reserve rooms, add guests and pay through **Stripe Checkout**.

**Java 17 · Spring Boot · Spring Security (JWT) · Spring Data JPA / Hibernate · PostgreSQL · Stripe · ModelMapper · Lombok · springdoc-openapi (Swagger) · Maven**

---

## ✨ Highlights

- **29 REST endpoints** across auth, browsing, bookings, user profile, hotel/room/inventory admin and Stripe webhooks.
- **No double-booking:** inventory rows are locked with `PESSIMISTIC_WRITE` while reserving, confirming and cancelling. Each room-date tracks `totalCount`, `reservedCount` and `bookedCount` separately.
- **Booking lifecycle with a 10-minute hold:** a reservation expires if it isn't paid within 10 minutes.
- **Dynamic pricing:** each pricing rule wraps the previous one (Strategy + Decorator), so a rule can be added or removed in one line.
- **Hourly repricing job:** a `@Scheduled` job pages through hotels 100 at a time, reprices the next 12 months of inventory, and stores the cheapest price per hotel per day so search stays fast.
- **Stripe payments:** Checkout Session creation, `checkout.session.completed` webhook confirmation, and automatic **refunds** on cancellation.
- **Role-based security:** stateless JWT auth (10-minute access tokens plus refresh tokens), BCrypt passwords, and `/admin/**` limited to `HOTEL_MANAGER`.
- **Consistent API responses:** a global response wrapper and exception handler give every endpoint the same success and error shape.

---

## 🔄 Booking lifecycle

```
 POST /bookings/init            POST /{id}/addGuests        POST /{id}/payments         Stripe webhook
┌──────────┐   add guests   ┌──────────────┐   checkout   ┌─────────────────┐  paid  ┌───────────┐
│ RESERVED │ ─────────────▶ │ GUESTS_ADDED │ ───────────▶ │ PAYMENT_PENDING │ ─────▶ │ CONFIRMED │
└──────────┘                └──────────────┘              └─────────────────┘        └─────┬─────┘
  rooms held 10 min                                                                        │ POST /{id}/cancel
  (reservedCount += n)                                                                     ▼
                                                                          ┌──────────────────────────┐
                                                                          │ CANCELLED + Stripe refund │
                                                                          └──────────────────────────┘
```

## 💸 Dynamic pricing chain

```
Base price ─▶ × surge factor ─▶ × 1.20 if occupancy > 80% ─▶ × 1.15 if check-in within 7 days ─▶ × 1.25 holiday
```

```java
PricingStrategy strategy = new BasePricingStrategy();
strategy = new SurgePricingStrategy(strategy);
strategy = new OccupancyPricingStrategy(strategy);
strategy = new UrgencyPricingStrategy(strategy);
strategy = new HolidaysPricingStrategy(strategy);
```

---

## 📚 API overview

| Area | Endpoints |
| --- | --- |
| **Auth** `/auth` | `POST /signup` · `POST /login` · `POST /refresh` |
| **Browse** `/hotels` | `GET /search` (city, dates, rooms; paginated) · `GET /{hotelId}/info` |
| **Bookings** `/bookings` | `POST /init` · `POST /{id}/addGuests` · `POST /{id}/payments` · `POST /{id}/cancel` · `POST /{id}/status` |
| **User** `/users` | `GET /profile` · `PATCH /profile` · `GET /myBookings` |
| **Admin: hotels** `/admin/hotels` | CRUD · `PATCH /{id}` (activate) · `GET /{id}/bookings` · `GET /{id}/reports` (confirmed bookings, revenue, average revenue) |
| **Admin: rooms** `/admin/hotels/{hotelId}/rooms` | CRUD |
| **Admin: inventory** `/admin/inventory` | `GET /rooms/{roomId}` · `PATCH /rooms/{roomId}` (surge factor, open/close dates) |
| **Webhooks** `/webhook` | `POST /payment` (Stripe) |

Interactive docs are served by springdoc at `/swagger-ui/index.html` once the app is running.

---

## 🗂️ Project structure

```
src/main/java/com/projects/hotelManagementApp
├── advice/       # Global response wrapper + exception handler
├── config/       # ModelMapper, Stripe config
├── controller/   # REST controllers (auth, browse, bookings, admin, webhook)
├── dto/          # Request / response DTOs
├── entity/       # JPA entities: Hotel, Room, Inventory, Booking, Guest, User, HotelMinPrice
├── repository/   # Spring Data repositories incl. locking JPQL queries
├── security/     # JWT filter, JWT service, auth service, security config
├── service/      # Business logic + scheduled pricing update
└── strategy/     # Pricing strategies (decorator chain)
```

---

## 🚀 Running locally

**Prerequisites:** Java 17, Maven, PostgreSQL, and a Stripe test account.

1. Create a database:
   ```sql
   CREATE DATABASE hotel_management;
   ```
2. Create `src/main/resources/application.properties`. It isn't committed, so keep your secrets out of git:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/hotel_management
   spring.datasource.username=postgres
   spring.datasource.password=<your-password>
   spring.jpa.hibernate.ddl-auto=update

   jwt.secretKey=<a-random-string-of-at-least-32-characters>
   frontend.url=http://localhost:3000

   stripe.secret.key=<sk_test_...>
   stripe.webhook.secret=<whsec_...>
   ```
3. Run it:
   ```bash
   ./mvnw spring-boot:run
   ```
4. Forward Stripe webhooks while testing payments:
   ```bash
   stripe listen --forward-to localhost:8080/webhook/payment
   ```

---

## 👤 Author

**Dhruv Lodaliya** · [LinkedIn](https://www.linkedin.com/in/dhruv-lodaliya/) · [GitHub](https://github.com/dhruv9596)
