Andrew Ton andrew.ton@stonybrook.edu
Sharanya Kataru sharanya.kataru@stonybrook.edu
Tamaz Gogoladze tamaz.gogoladze@stonybrook.edu


# GUI Improvements (Extra Credit)

As part of **Project Assignment 3**, our team implemented enhancements to the TA-provided JSP GUI while maintaining the original structure and functionality of the application. These improvements were made to increase clarity, usability, visual consistency, and overall user experience.

Below are the enhancements added across multiple JSP pages:

### **1. Consistent Styling Across All Pages**

* Added integration with a custom **style.css** file to achieve uniform spacing, padding, and responsive layout behavior.
* Standardized all headings, page titles, and section spacing to improve readability.
* Applied consistent Bootstrap classes (`container`, `pt-3`, `card`, etc.) to unify the interface design.

### **2. Card-Based Layout for All Forms and Menus**

* Converted all option sections on home pages (Customer, Customer Representative, Manager) into **Bootstrap card components**, matching modern UI standards.
* Improved grouping of related actions, making navigation more intuitive for users.

### **3. Improved Button Styling and Color Consistency**

* Standardized button colors based on action type:

  * **Primary (Blue):** Default actions such as submit, view, or search.
  * **Success (Green):** High-visibility actions such as booking or recommendations.
  * **Danger (Red):** Logout or irreversible actions.
* Updated outdated or inconsistent colors used in the original TA GUI.

### **4. Form Layout Enhancements**

* Reformatted all form fields for better spacing and alignment.
* Added consistent Bootstrap `form-group` wrappers to improve readability.
* Ensured labels and inputs are properly aligned for accessibility and easier data entry.

### **5. Improved Page Structure & Spacing**

* Added margin/padding around headings and sections to reduce clutter.
* Used Bootstrap grid (`row`/`col`) more effectively to align cards and forms.
* Removed unnecessary `<br>` tags and replaced them with modern spacing utilities.

### **6. Enhanced Home Navigation**

* Standardized the **Home** button on all sub-pages and ensured it uses consistent styling.
* Ensured all pages now have a clear return path to the appropriate dashboard.

### **7. Improved Readability of Tables**

* Unified table styling using Bootstrap table classes (`table`, `table-striped`) for:

  * Most Active Flights
  * Customer lists
  * Employee lists
  * Reservations tables
* Improved column spacing and alignment.

---

## Why These Improvements Matter

These UI enhancements:

* Make the system easier and faster to use.
* Improve clarity and presentation for all user roles.
* Ensure the TA’s GUI has a consistent modern look when run locally.
* Keep **all original backend logic and structure intact**, making the modifications safe and compliant with project requirements.

---

