# PostgreSQL Setup for Bank Management System

## Option 1: Docker (Recommended)

### Quick Start with Docker
```bash
# Pull and run PostgreSQL container
docker run --name bankdb-postgres \
  -e POSTGRES_DB=bankdb \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=password \
  -p 5432:5432 \
  -d postgres:15

# Check if container is running
docker ps
```

### Stop/Start the container
```bash
# Stop
docker stop bankdb-postgres

# Start
docker start bankdb-postgres

# Remove (when done)
docker rm -f bankdb-postgres
```

## Option 2: Local PostgreSQL Installation

### Windows Installation
1. Download PostgreSQL from: https://www.postgresql.org/download/windows/
2. Run the installer and set:
   - Username: `postgres`
   - Password: `password`
   - Port: `5432`
3. Create database:
   ```sql
   CREATE DATABASE bankdb;
   ```

### Using pgAdmin
1. Open pgAdmin (installed with PostgreSQL)
2. Connect to localhost:5432
3. Create new database called `bankdb`

## Configuration Details

The application is configured to connect to:
- **Host**: localhost
- **Port**: 5432
- **Database**: bankdb
- **Username**: postgres
- **Password**: password

## Environment Variables (Optional)

You can override database settings using environment variables:

```bash
export DB_HOST=localhost
export DB_PORT=5432
export DB_NAME=bankdb
export DB_USERNAME=postgres
export DB_PASSWORD=your_password
```

Then update application.properties:
```properties
spring.datasource.url=jdbc:postgresql://${DB_HOST:localhost}:${DB_PORT:5432}/${DB_NAME:bankdb}
spring.datasource.username=${DB_USERNAME:postgres}
spring.datasource.password=${DB_PASSWORD:password}
```

## Production Considerations

For production, consider:
1. **Change default password**
2. **Use connection pooling** (HikariCP is included by default)
3. **Set hibernate.ddl-auto=validate** instead of create-drop
4. **Enable SSL**: Add `?sslmode=require` to JDBC URL
5. **Use environment variables** for sensitive data

## Verification

After starting PostgreSQL and the application, you can:
1. Check application logs for successful connection
2. Connect to database using pgAdmin or psql
3. Verify tables are created: `accounts` and `transfers`
