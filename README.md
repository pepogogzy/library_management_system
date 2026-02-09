# Library Management System

A Spring Boot REST API for managing a library with books, authors, countries, and user wishlists.

Created as a laboratory exercise/project for the subject "Electronic and Mobile Commerce".

## Getting Started

Run the application:
```bash
mvn spring-boot:run
```

Access the application at `http://localhost:8080`

## Default Credentials

| Username | Password | Role |
|----------|----------|------|
| admin | admin123 | Librarian |
| user | user123 | User |

## API Endpoints

### Books
- `GET /api/books` - List all books
- `GET /api/books/{id}` - Get book by ID
- `POST /api/books/add` - Create book
- `PUT /api/books/edit/{id}` - Update book
- `DELETE /api/books/delete/{id}` - Delete book

### Authors
- `GET /api/authors` - List all authors
- `GET /api/authors/{id}` - Get author by ID
- `POST /api/authors/add` - Create author
- `PUT /api/authors/edit/{id}` - Update author
- `DELETE /api/authors/delete/{id}` - Delete author

### Countries
- `GET /api/countries` - List all countries
- `GET /api/countries/{id}` - Get country by ID
- `POST /api/countries/add` - Create country
- `PUT /api/countries/edit/{id}` - Update country
- `DELETE /api/countries/delete/{id}` - Delete country

### Wishlist
- `GET /wishlist?username={username}` - View user's wishlist
- `POST /wishlist/add/{bookId}?username={username}` - Add book to wishlist
- `POST /wishlist/rent?username={username}` - Rent all books from wishlist

## Data Model

- **Country**: name, continent
- **Author**: firstName, lastName, country
- **Book**: name, category (NOVEL, THRILLER, HISTORY, DRAMA, ROMANCE, FANTASY, BIOGRAPHY, CLASSICS, SCIENCE_FICTION), author, availableCopies
- **User**: username, password, role (ROLE_LIBRARIAN, ROLE_USER)
- **Wishlist**: collection of books per user

## Sample Data

On startup, the system loads:
- 6 countries (USA, UK, France, Germany, Japan, Italy)
- 6 authors
- 10 books
- 2 users


