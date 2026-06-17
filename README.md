# Bai tap 2 - Bao mat REST API va CSRF

## Phan tich

Ung dung web truyen thong thuong dung session va cookie. Sau khi dang nhap, trinh duyet tu dong gui cookie session trong moi request. Vi cookie duoc gui tu dong, attacker co the loi dung nguoi dung da dang nhap de gui request thay doi du lieu. CSRF token giup server phan biet request hop le voi request bi gia mao.

REST API stateless cho mobile app thuong khong dung form login va khong dua vao cookie session. Client tu gan token vao header:

```http
Authorization: Bearer <token>
```

Header nay khong duoc trinh duyet tu dong gan nhu cookie, nen co the tat CSRF cho API stateless neu API khong dung cookie de xac thuc. Tuy nhien, khong nen tat CSRF mu quang cho toan bo he thong neu van co phan web session-based, vi cac chuc nang nhu doi mat khau, tao don hang, cap quyen co the bi tan cong CSRF.

## Rule da cau hinh

- `POST /api/auth/register`: public.
- `POST /api/auth/login`: public.
- Tat form login.
- Tat logout va session phia server.
- Tat CSRF trong API filter chain vi API dung Bearer token trong header.
- Moi endpoint `/api/**` con lai can token hop le.

## Tai khoan test

| Username | Password |
|---|---|
| `mobile` | `password` |

Login tra ve Bearer token HMAC demo co username va thoi han het han. Token nay khong dung `HttpSession`.

## Chay project

```bash
mvn spring-boot:run
```

Ung dung chay o:

```text
http://localhost:8082
```

## Test bang curl

Login:

```bash
curl -X POST http://localhost:8082/api/auth/login \
  -H "Content-Type: application/json" \
  -d "{\"username\":\"mobile\",\"password\":\"password\"}"
```

Goi API protected:

```bash
curl http://localhost:8082/api/customers \
  -H "Authorization: Bearer <accessToken>"
```

Neu khong co token, `/api/customers` tra ve `401 Unauthorized`.
