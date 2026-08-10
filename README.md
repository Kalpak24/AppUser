# GrowBuddy - Nursery & Gardening Android App

GrowBuddy is a comprehensive, feature-rich Android application designed for plant enthusiasts, gardeners, and nursery businesses. The app provides a seamless interface to browse plant catalogs, seeds, and gardening tools, manage a shopping cart, place orders, request repair services, and track shipping status. It also includes an administrative portal for uploading new products and managing catalogs.

---

## 📱 Screen Gallery

Here is a visual overview of GrowBuddy's user interface and key features:

| Onboarding & Login | Product & Order Placement | Admin & Status |
| :---: | :---: | :---: |
| <img src="screenshots/onboarding.png" width="220" alt="Onboarding Screen" /><br>**Get Started / Splash Screen** | <img src="screenshots/product_card.png" width="220" alt="Product Card" /><br>**Product Card & Catalog** | <img src="screenshots/upload_product.png" width="220" alt="Upload Product" /><br>**Admin Upload Portal** |
| <img src="screenshots/login.png" width="220" alt="Login Screen" /><br>**Secure Login & Authentication** | <img src="screenshots/place_order.png" width="220" alt="Place Order Form" /><br>**Customer Order Details** | <img src="screenshots/order_status.png" width="220" alt="Order Status" /><br>**Order Tracking & Status** |

---

## ✨ Features

- **🔐 Secure Authentication:** Full Sign-In and Sign-Up flows backed by Firebase Authentication.
- **🌱 Category-wise Catalog:** Separate views/fragments for Plants, Seeds, and Gardening Tools.
- **🛒 Interactive Shopping Cart:** Add, view, edit quantities, and delete items with real-time total calculations.
- **📦 Order Management:** Structured checkout form collecting customer details (Name, Address, Mobile, Email) before order placement.
- **🛠️ Repair & Maintenance Services:** In-app service requests for plant care and equipment repair.
- **👑 Admin Controls:** Built-in form to upload products directly to the database with product headline, description, price, and image.
- **🔔 Live Order Status:** Track order status in real time (e.g., Shipped, In-Progress, or Rejected notifications).

---

## 🛠️ Tech Stack & Architecture

- **Language:** Java (Android SDK 34 / JDK 17 compatible)
- **Minimum SDK:** Android API Level 24 (Nougat)
- **Target SDK:** Android API Level 34 (Upside Down Cake)
- **Build System:** Gradle (Kotlin DSL - `.gradle.kts`)
- **Third-Party Libraries:**
  - **Firebase SDK:** Realtime Database, Firestore, Authentication, and Cloud Storage.
  - **Glide & Picasso:** Fast image loading and caching.
  - **Lottie:** Smooth animations.
  - **RoundedImageView:** Modern rounded-corner product image UI.
  - **SDP / SSP:** Responsive layout scaling for different screen sizes.

---

## 🔑 Security & Configuration Setup

> [!IMPORTANT]
> To prevent unauthorized access, hardcoded Firebase API keys have been removed. You must configure your own Firebase project credentials before building and running the application.

There are two ways to configure the Firebase connection:

### Option 1: Replace Placeholder API Keys (Recommended for quick testing)
1. Open the [google-services.json](file:///d:/solyn/Git%20Hub%20Mange/AppUser/app/google-services.json) file located at `app/google-services.json`.
2. Locate the multiple occurrences of the `"YOUR_FIREBASE_API_KEY"` placeholder.
3. Replace `"YOUR_FIREBASE_API_KEY"` with the actual **Web API Key** from your Firebase Project Settings.
   ```json
   "api_key": [
     {
       "current_key": "YOUR_FIREBASE_API_KEY"
     }
   ]
   ```

### Option 2: Use your own downloaded `google-services.json`
1. Go to the [Firebase Console](https://console.firebase.google.com/).
2. Create or select a Firebase project.
3. Add an Android App to the project and enter the package name `com.example.appuser`.
4. Download the custom `google-services.json` configuration file.
5. Place the downloaded file into the `app/` directory of the project, overwriting the existing one.
6. Enable the following services in your Firebase Console:
   - **Authentication** (Email/Password provider)
   - **Realtime Database**
   - **Cloud Firestore**
   - **Cloud Storage**

---

## 🚀 How to Run the Project

1. Install **Android Studio** (Hedgehog or newer recommended).
2. Clone this repository to your local system.
3. Open the project in Android Studio (it will automatically import and trigger the Gradle sync).
4. Make sure you have completed the **Firebase Setup** described in the section above.
5. Connect an Android device with Developer Options enabled or launch an emulator.
6. Click **Run** (`Shift + F10` or the green play button in the toolbar) to build and deploy the app.
