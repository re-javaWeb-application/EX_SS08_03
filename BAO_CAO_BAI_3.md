# Bai 3 - Validator dac thu nganh Ngan hang FinTech

## Phan 1 - Phan tich I/O va thiet ke giai phap

### Input

- `withdrawAmount`: so tien khach hang muon rut ve ngan hang lien ket.
- Kieu du lieu de xuat: `BigDecimal`, vi tien te nen tranh dung `double`/`float`.
- Du lieu co the hop le: `50000`, `60000`, `150000`.
- Du lieu bay loi: `null`, `-50000`, `55000`, `10000`.

### Output

- Hop le: request duoc xu ly tiep.
- Khong hop le: Bean Validation tra ve loi tren field `withdrawAmount`.

### Thiet ke giai phap

Dung Custom Annotation `@ValidWithdrawAmount` de tach logic nghiep vu khoi Controller. Controller chi nhan DTO da duoc validate bang `@Valid`, khong viet if-else kiem tra so tien rut trong Controller.

DTO ap dung dong thoi:

- `@NotNull`: bat loi null.
- `@ValidWithdrawAmount`: bat loi nho hon 50.000 VNĐ, so am, va khong la boi so cua 10.000 VNĐ.

Theo Best Practice cua Bean Validation, custom validator nen tra ve `true` neu gia tri la `null`. Viec bat buoc khong null nen giao cho annotation rieng la `@NotNull`. Cach nay giup moi annotation co dung mot trach nhiem.

### Pseudocode

```text
function isValid(withdrawAmount):
    if withdrawAmount == null:
        return true

    if withdrawAmount < 50000:
        return false

    if withdrawAmount % 10000 != 0:
        return false

    return true
```

## Phan 2 - Trien khai

- Annotation: `src/main/java/com/re/k24_cntt1_huynhlatienloc_de01/validation/ValidWithdrawAmount.java`
- Validator: `src/main/java/com/re/k24_cntt1_huynhlatienloc_de01/validation/WithdrawAmountValidator.java`
- DTO: `src/main/java/com/re/k24_cntt1_huynhlatienloc_de01/dto/WithdrawRequestDTO.java`
- Config Spring MVC: `src/main/java/com/re/k24_cntt1_huynhlatienloc_de01/config/WebMvcConfig.java`
