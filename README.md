# تطبيق "توصيل" - Super App للخدمات المتعددة

تطبيق Android أصلي (Kotlin + Jetpack Compose) يوفر ثلاث خدمات رئيسية:
- **Market** - توصيل بقالة/مطاعم
- **Ride** - حجز تكسي/دراجة نارية
- **Courier** - إرسال طرود عبر دراجات

---

## المميزات التقنية

### المعمارية
- **Clean Architecture** + **MVVM** + **Modularization**
- **Multi-module**: core, feature modules منفصلة
- **Hilt** للـ Dependency Injection
- **Jetpack Compose** مع Material 3 للـ UI
- **Kotlin Flow** و **StateFlow** لإدارة الحالة
- **Room Database** للتخزين المحلي
- **Retrofit + OkHttp** للـ Networking
- **DataStore** للإعدادات
- **WorkManager** للمهام الخلفية

### التقنيات المستخدمة
| الطبقة | التقنية |
|---------|---------|
| UI | Jetpack Compose + Material 3 |
| State | StateFlow / Compose State |
| DI | Hilt |
| Network | Retrofit + OkHttp + Kotlinx Serialization |
| DB | Room + DataStore |
| Maps | Google Maps SDK / Mapbox |
| Location | FusedLocationProvider |
| Real-time | Firebase Messaging + WebSocket |
| Images | Coil |
| Testing | JUnit, MockK, Compose Testing, Turbine |

---

## هيكل المشروع

```
DeliveryApp/
├── app/                          # Application module
├── core/
│   ├── common/                   # Extensions, Constants, Utils
│   ├── data/                     # Room, Retrofit, Repository, DataStore
│   ├── domain/                   # Entities, Repository Interfaces, Use Cases
│   ├── navigation/               # Navigation Graph, Deep Links
│   ├── ui/                       # Design System (Theme, Components)
│   ├── di/                       # Hilt Modules
│   └── worker/                   # WorkManager Jobs
├── feature/
│   ├── auth/                     # Phone Auth, OTP, Profile Setup
│   ├── home/                     # Home Screen, Service Switcher
│   ├── market/                   # Stores, Products, Cart, Orders
│   ├── ride/                     # Booking, Tracking, History
│   ├── courier/                  # Create Shipment, Tracking, History
│   ├── wallet/                   # Balance, Transactions, Payment Methods
│   ├── notifications/            # Push, In-app Notifications
│   └── settings/                 # App Settings
├── gradle/
│   └── libs.versions.toml        # Version Catalog
└── build.gradle.kts
```

---

## المتطلبات

- **Android Studio** Koala (2024.1.1) أو أحدث
- **JDK 17**
- **Android SDK** API 34
- **Google Maps API Key** (للخرائط)
- **Firebase Project** (للإشعارات)

---

## إعداد المشروع

### 1. استنساخ المشروع
```bash
git clone <repository-url>
cd DeliveryApp
```

### 2. إعداد مفاتيح API

إنشاء ملف `local.properties` في جذر المشروع:
```properties
MAPS_API_KEY=your_google_maps_api_key_here
FIREBASE_SENDER_ID=your_firebase_sender_id_here
```

أو إضافة متغيرات البيئة:
```bash
export MAPS_API_KEY="your_key"
export FIREBASE_SENDER_ID="your_sender_id"
```

### 3. إعداد Firebase
1. أنشئ مشروع Firebase في [Firebase Console](https://console.firebase.google.com)
2. أضف تطبيق Android بـ Package Name: `com.delivery.app`
3. حمل `google-services.json` وضعه في `app/`
4. فعّل **Firebase Cloud Messaging**

### 4. إعداد Google Maps
1. اذهب إلى [Google Cloud Console](https://console.cloud.google.com)
2. فعّل **Maps SDK for Android** و **Places API**
3. أنشئ API Key وأضفه في `local.properties`

### 5. بناء المشروع
```bash
./gradlew clean assembleDevDebug
```

أو من Android Studio:
1. اختر Build Variant: `devDebug`
2. اضغط Run

---

## Build Variants

| Flavor | Application ID | Base URL | الاستخدام |
|--------|---------------|----------|-----------|
| `dev` | `com.delivery.app.dev` | `https://dev-api.example.com` | التطوير اليومي |
| `staging` | `com.delivery.app.staging` | `https://staging-api.example.com` | الاختبار قبل الإنتاج |
| `prod` | `com.delivery.app` | `https://api.example.com` | الإنتاج |

### تشغيل كل Variant
```bash
# Development
./gradlew installDevDebug

# Staging
./gradlew installStagingDebug

# Production (يتطلب signing)
./gradlew assembleProdRelease
```

---

## الميزات المنفذة

### ✅ Core & Architecture
- [x] Multi-module Clean Architecture
- [x] Hilt DI Setup
- [x] Navigation مع Nested Graphs + Deep Links
- [x] Design System (Colors, Typography, Shapes, Components)
- [x] RTL Support كامل
- [x] Room Database مع Type Converters
- [x] Retrofit API Service مع Interceptors
- [x] Repository Pattern مع Offline-First
- [x] DataStore Preferences

### ✅ Authentication
- [x] Phone Number Input مع Validation
- [x] OTP Verification (6-digit)
- [x] Profile Setup (Name, Email)
- [x] Token Refresh تلقائي
- [x] Logout & Clear Data

### ✅ Home Screen
- [x] Location Picker
- [x] Global Search Bar
- [x] Service Switcher (Market/Ride/Courier)
- [x] Dynamic Content per Service
- [x] Promotions Carousel
- [x] Categories Horizontal Scroll

### ✅ Market (السوق)
- [x] Store Listing مع Filters
- [x] Store Detail مع Products
- [x] Product Detail مع Options/Variants
- [x] Shopping Cart مع Quantity Control
- [x] Promo Code Input
- [x] Checkout Flow
- [x] Order Tracking
- [x] Order History

### ✅ Ride (التكسي/الدراجة)
- [x] Pickup/Dropoff Location Input
- [x] Vehicle Type Selection (Economy, Comfort, Bike, Van)
- [x] Fare Estimation مع Breakdown
- [x] Ride Request Flow
- [x] Real-time Tracking (Simulated)
- [x] Driver Info Card
- [x] Ride History مع Rating

### ✅ Courier (الطرود)
- [x] Pickup/Dropoff Location Input
- [x] Package Type Selector (Document, Small, Medium, Large, Fragile, Cold)
- [x] Weight & Dimensions Input
- [x] Requires Signature Toggle
- [x] Declared Value (Insurance)
- [x] Dynamic Pricing
- [x] Shipment Creation
- [x] Real-time Tracking
- [x] Courier Info
- [x] Shipment History

### ✅ Wallet (المحفظة)
- [x] Balance Display
- [x] Quick Actions (Add Money, Payment Methods, Coupons, History)
- [x] Payment Methods Management
- [x] Coupons List مع Types
- [x] Transaction History مع Types
- [x] Add Money Flow

---

## المهام المتبقية (TODO)

### عالية الأولوية
- [ ] **Google Maps Integration** - دمج Maps Compose للخرائط الحقيقية
- [ ] **WebSocket Real-time** - تتبع السائق/المندوب المباشر
- [ ] **Firebase Push Notifications** - إشعارات حالة الطلب/الرحلة
- [ ] **Payment Gateway Integration** - Apple Pay, Google Pay, بطاقات
- [ ] **Place Autocomplete API** - البحث عن المواقع
- [ ] **Unit & UI Tests** - تغطية الاختبارات

### متوسطة الأولوية
- [ ] **Offline Support** - Sync عند عودة الاتصال
- [ ] **Image Caching Optimization** - Coil Configuration
- [ ] **Performance Profiling** - Baseline Profiles
- [ ] **Accessibility** - TalkBack, Content Descriptions
- [ ] **Deep Links Handling** - روابط مشاركة الرحلة/الطلب

### منخفضة الأولوية
- [ ] **Chat Support** - دردشة مع السائق/المندوب/الدعم
- [ ] **Loyalty Program** - نقاط، مستويات
- [ ] **Subscription Plans** - اشتراكات توصيل مجاني
- [ ] **Multi-language** - English, Kurdish
- [ ] **Dark Mode Toggle** - في الإعدادات
- [ ] **Driver/Courier App** - تطبيق منفصل للسائقين

---

## تشغيل الاختبارات

```bash
# Unit Tests
./gradlew testDevDebugUnitTest

# Instrumented Tests (يتطلب محاكي/جهاز)
./gradlew connectedDevDebugAndroidTest

# جميع الاختبارات
./gradlew check
```

---

## المساهمة

1. Fork المشروع
2. أنشئ branch جديد: `git checkout -b feature/amazing-feature`
3. Commit التغييرات: `git commit -m 'Add amazing feature'`
4. Push للـ branch: `git push origin feature/amazing-feature`
5. افتح Pull Request

---

## الترخيص

هذا المشروع مرخص تحت رخصة MIT - راجع ملف [LICENSE](LICENSE) للتفاصيل.

---

## الدعم

للأسئلة والمساعدة:
- افتح Issue في GitHub
- راجع [المستندات](docs/) (قريباً)
- تواصل مع الفريق: dev@delivery.example.com

---

## خارطة الطريق (Roadmap)

### Version 1.1 (Q1 2025)
- [ ] Maps Integration حقيقية
- [ ] Push Notifications
- [ ] Payment Integration
- [ ] Chat Support أساسي

### Version 1.2 (Q2 2025)
- [ ] Offline Mode
- [ ] Loyalty Program
- [ ] Subscription Plans
- [ ] Performance Optimization

### Version 2.0 (Q3 2025)
- [ ] Driver/Courier App
- [ ] Admin Dashboard
- [ ] Analytics Dashboard
- [ ] Multi-city Support

---

**تم تطويره بـ ❤️ لفريق توصيل**