# Curl 冒烟测试清单（PetClinic）

> 说明：项目默认端口是 `8081`，以下命令按“先读后写”的冒烟顺序排列。  
> 启动项目后逐条执行即可。

## 1) 首页可访问

```bash
curl -i http://127.0.0.1:8081/
```

## 2) Owner 查询页可访问

```bash
curl -i http://127.0.0.1:8081/owners/find
```

## 3) 按初始化数据查询（Davis）

```bash
curl -i "http://127.0.0.1:8081/owners?lastName=Davis"
```

## 4) 查看初始化 owner 详情（ownerId=1）

```bash
curl -i http://127.0.0.1:8081/owners/1
```

## 5) 医生 HTML 页面

```bash
curl -i http://127.0.0.1:8081/vets.html
```

## 6) 医生 JSON 接口

```bash
curl -i http://127.0.0.1:8081/vets
```

## 7) 新增 Owner（正向）

```bash
curl -i -X POST http://127.0.0.1:8081/owners/new \
  -H 'Content-Type: application/x-www-form-urlencoded' \
  --data 'firstName=Curl&lastName=Auto&address=No.1+Test+Road&city=Shanghai&telephone=1391234567'
```

## 8) 新增 Owner（反向：电话非法）

```bash
curl -i -X POST http://127.0.0.1:8081/owners/new \
  -H 'Content-Type: application/x-www-form-urlencoded' \
  --data 'firstName=Bad&lastName=Phone&address=Err+Road&city=ErrCity&telephone=123'
```

## 9) 给 ownerId=1 新增宠物

```bash
curl -i -X POST http://127.0.0.1:8081/owners/1/pets/new \
  -H 'Content-Type: application/x-www-form-urlencoded' \
  --data 'name=CurlPet20260314&birthDate=2020-01-02&type=dog'
```

## 10) 给 ownerId=1, petId=1 新增就诊记录

```bash
curl -i -X POST http://127.0.0.1:8081/owners/1/pets/1/visits/new \
  -H 'Content-Type: application/x-www-form-urlencoded' \
  --data 'date=2026-03-14&description=curl+visit+check'
```

