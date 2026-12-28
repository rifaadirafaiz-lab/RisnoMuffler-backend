# Risno Muffler - Backend (Spring Boot, Modular Monolith)

## Menjalankan
1. Nyalakan MySQL.
2. Buat `application-local.properties` di folder ini: `spring.datasource.password=PASSWORD_MYSQL_KAMU`
3. `mvn spring-boot:run` (atau Run `BackendApplication` di IDE), lalu buka http://localhost:8080/api/products

## Endpoint
| Method | URL | Keterangan |
|---|---|---|
| GET | /api/products?q=&type= | Daftar, cari, filter |
| GET | /api/products/{id} | Detail |
| POST | /api/products | Tambah (header X-Admin-Key) |
| PUT | /api/products/{id} | Ubah (header X-Admin-Key) |
| DELETE | /api/products/{id} | Hapus (header X-Admin-Key) |

## Struktur
`catalog/{web,application,domain,persistence}` adalah modul katalog, `shared` berisi kebutuhan lintas modul.
