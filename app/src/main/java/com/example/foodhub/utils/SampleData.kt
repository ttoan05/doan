package com.example.foodhub.utils

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import com.example.foodhub.R
import com.example.foodhub.data.DatabaseHelper
import com.example.foodhub.data.model.CartItem
import com.example.foodhub.data.model.Food
import com.example.foodhub.data.model.Restaurant
import java.io.File

object SampleData {

    private val _categories = mutableListOf("Tất cả", "Cơm", "Phở", "Bánh mì", "Gà rán", "Mì", "Đồ uống", "Bún đậu", "Ăn vặt")
    val CATEGORIES: List<String>
        get() = _categories

    val DEFAULT_FOODS = listOf(
        // 1. Quán Phở Tuyệt (4 món)
        Food(1, "Phở Đặc Biệt Thập Cẩm", "Quán Phở Tuyệt", 4.9, 150, "65.000đ", "Phở", "🍜", Color.parseColor("#E63946"), Color.parseColor("#C1121F"), R.drawable.img_pho_dacthiet,
            sizesJson = FoodSizeHelper.sizesToJson(FoodSizeHelper.getDefaultSizes("Phở Đặc Biệt Thập Cẩm", "Phở")),
            toppingsJson = FoodSizeHelper.toppingsToJson(FoodSizeHelper.getDefaultToppings("Phở Đặc Biệt Thập Cẩm", "Phở"))
        ),
        Food(2, "Phở Tái Lăn", "Quán Phở Tuyệt", 4.8, 120, "55.000đ", "Phở", "🍜", Color.parseColor("#E63946"), Color.parseColor("#C1121F"), R.drawable.img_pho_tailan,
            sizesJson = FoodSizeHelper.sizesToJson(FoodSizeHelper.getDefaultSizes("Phở Tái Lăn", "Phở")),
            toppingsJson = FoodSizeHelper.toppingsToJson(FoodSizeHelper.getDefaultToppings("Phở Tái Lăn", "Phở"))
        ),
        Food(3, "Phở Gà Ta Xé Phay", "Quán Phở Tuyệt", 4.7, 95, "50.000đ", "Phở", "🍜", Color.parseColor("#E63946"), Color.parseColor("#C1121F"), R.drawable.img_pho_gaxephay,
            sizesJson = FoodSizeHelper.sizesToJson(FoodSizeHelper.getDefaultSizes("Phở Gà Ta Xé Phay", "Phở")),
            toppingsJson = FoodSizeHelper.toppingsToJson(FoodSizeHelper.getDefaultToppings("Phở Gà Ta Xé Phay", "Phở"))
        ),
        Food(4, "Quẩy Giòn & Trứng Chần (Combo thêm)", "Quán Phở Tuyệt", 4.6, 80, "15.000đ", "Phở", "🥚", Color.parseColor("#F4A261"), Color.parseColor("#E76F51"), R.drawable.img_pho_quaytrung,
            sizesJson = FoodSizeHelper.sizesToJson(FoodSizeHelper.getDefaultSizes("Quẩy Giòn & Trứng Chần", "Phở")),
            toppingsJson = FoodSizeHelper.toppingsToJson(FoodSizeHelper.getDefaultToppings("Quẩy Giòn & Trứng Chần", "Phở"))
        ),

        // 2. KFC Việt Nam (4 món)
        Food(5, "Combo Gà Rán (2 Miếng)", "KFC Việt Nam", 4.9, 230, "79.000đ", "Gà rán", "🍗", Color.parseColor("#E76F51"), Color.parseColor("#C1440E"), R.drawable.img_kfc_combogaran,
            sizesJson = FoodSizeHelper.sizesToJson(FoodSizeHelper.getDefaultSizes("Combo Gà Rán", "Gà rán")),
            toppingsJson = FoodSizeHelper.toppingsToJson(FoodSizeHelper.getDefaultToppings("Combo Gà Rán", "Gà rán"))
        ),
        Food(6, "Burger Zinger", "KFC Việt Nam", 4.8, 140, "55.000đ", "Gà rán", "🍔", Color.parseColor("#E76F51"), Color.parseColor("#C1440E"), R.drawable.img_kfc_burgerzinger,
            sizesJson = FoodSizeHelper.sizesToJson(FoodSizeHelper.getDefaultSizes("Burger Zinger", "Gà rán")),
            toppingsJson = FoodSizeHelper.toppingsToJson(FoodSizeHelper.getDefaultToppings("Burger Zinger", "Gà rán"))
        ),
        Food(7, "Gà Viên Popcorn (Cỡ Vừa)", "KFC Việt Nam", 4.7, 110, "42.000đ", "Gà rán", "🍗", Color.parseColor("#E76F51"), Color.parseColor("#C1440E"), R.drawable.img_kfc_popcorn,
            sizesJson = FoodSizeHelper.sizesToJson(FoodSizeHelper.getDefaultSizes("Gà Viên Popcorn", "Gà rán")),
            toppingsJson = FoodSizeHelper.toppingsToJson(FoodSizeHelper.getDefaultToppings("Gà Viên Popcorn", "Gà rán"))
        ),
        Food(8, "Bánh Trứng Egg Tart (Hộp 4 cái)", "KFC Việt Nam", 4.9, 180, "58.000đ", "Gà rán", "🥧", Color.parseColor("#F9C74F"), Color.parseColor("#F4A261"), R.drawable.img_kfc_eggtart,
            sizesJson = FoodSizeHelper.sizesToJson(FoodSizeHelper.getDefaultSizes("Bánh Trứng Egg Tart", "Gà rán")),
            toppingsJson = FoodSizeHelper.toppingsToJson(FoodSizeHelper.getDefaultToppings("Bánh Trứng Egg Tart", "Gà rán"))
        ),

        // 3. Bánh mì Sài Gòn (4 món)
        Food(9, "Bánh Mì Thập Cẩm Đặc Biệt", "Bánh mì Sài Gòn", 4.8, 210, "30.000đ", "Bánh mì", "🥖", Color.parseColor("#F4A261"), Color.parseColor("#F9C74F"), R.drawable.img_banhmi_thapcam,
            sizesJson = FoodSizeHelper.sizesToJson(FoodSizeHelper.getDefaultSizes("Bánh Mì Thập Cẩm", "Bánh mì")),
            toppingsJson = FoodSizeHelper.toppingsToJson(FoodSizeHelper.getDefaultToppings("Bánh Mì Thập Cẩm", "Bánh mì"))
        ),
        Food(10, "Bánh Mì Heo Quay Da Giòn", "Bánh mì Sài Gòn", 4.9, 195, "32.000đ", "Bánh mì", "🥖", Color.parseColor("#F4A261"), Color.parseColor("#F9C74F"), R.drawable.img_banhmi_heoquay,
            sizesJson = FoodSizeHelper.sizesToJson(FoodSizeHelper.getDefaultSizes("Bánh Mì Heo Quay", "Bánh mì")),
            toppingsJson = FoodSizeHelper.toppingsToJson(FoodSizeHelper.getDefaultToppings("Bánh Mì Heo Quay", "Bánh mì"))
        ),
        Food(11, "Bánh Mì Chảo Ốp La Xíu Mại", "Bánh mì Sài Gòn", 4.7, 130, "45.000đ", "Bánh mì", "🍳", Color.parseColor("#F4A261"), Color.parseColor("#F9C74F"), R.drawable.img_banhmi_chao,
            sizesJson = FoodSizeHelper.sizesToJson(FoodSizeHelper.getDefaultSizes("Bánh Mì Chảo", "Bánh mì")),
            toppingsJson = FoodSizeHelper.toppingsToJson(FoodSizeHelper.getDefaultToppings("Bánh Mì Chảo", "Bánh mì"))
        ),
        Food(12, "Cà Phê Sữa Đá Sài Gòn", "Bánh mì Sài Gòn", 4.8, 160, "20.000đ", "Đồ uống", "☕", Color.parseColor("#457B9D"), Color.parseColor("#1D3557"), R.drawable.img_banhmi_caphesua,
            sizesJson = FoodSizeHelper.sizesToJson(FoodSizeHelper.getDefaultSizes("Cà Phê Sữa Đá", "Đồ uống")),
            toppingsJson = FoodSizeHelper.toppingsToJson(FoodSizeHelper.getDefaultToppings("Cà Phê Sữa Đá", "Đồ uống"))
        ),

        // 4. Bún Đậu Mắm Tôm A Chảnh (4 món)
        Food(13, "Bún Đậu Tá Lả (Phần Đặc Biệt)", "Bún Đậu Mắm Tôm A Chảnh", 4.9, 250, "65.000đ", "Bún đậu", "🍱", Color.parseColor("#43AA8B"), Color.parseColor("#277DA1"), R.drawable.img_bundau_tala,
            sizesJson = FoodSizeHelper.sizesToJson(FoodSizeHelper.getDefaultSizes("Bún Đậu Tá Lả", "Bún đậu")),
            toppingsJson = FoodSizeHelper.toppingsToJson(FoodSizeHelper.getDefaultToppings("Bún Đậu Tá Lả", "Bún đậu"))
        ),
        Food(14, "Bún Đậu Thịt Luộc Chả Cốm", "Bún Đậu Mắm Tôm A Chảnh", 4.8, 170, "45.000đ", "Bún đậu", "🍱", Color.parseColor("#43AA8B"), Color.parseColor("#277DA1"), R.drawable.img_bundau_thitluoc,
            sizesJson = FoodSizeHelper.sizesToJson(FoodSizeHelper.getDefaultSizes("Bún Đậu Thịt Luộc", "Bún đậu")),
            toppingsJson = FoodSizeHelper.toppingsToJson(FoodSizeHelper.getDefaultToppings("Bún Đậu Thịt Luộc", "Bún đậu"))
        ),
        Food(15, "Nem Chua Rán Hà Nội", "Bún Đậu Mắm Tôm A Chảnh", 4.7, 140, "35.000đ", "Ăn vặt", "🥢", Color.parseColor("#43AA8B"), Color.parseColor("#277DA1"), R.drawable.img_bundau_nemchua,
            sizesJson = FoodSizeHelper.sizesToJson(FoodSizeHelper.getDefaultSizes("Nem Chua Rán", "Ăn vặt")),
            toppingsJson = FoodSizeHelper.toppingsToJson(FoodSizeHelper.getDefaultToppings("Nem Chua Rán", "Ăn vặt"))
        ),
        Food(16, "Trà Tắc Khổng Lồ", "Bún Đậu Mắm Tôm A Chảnh", 4.8, 190, "15.000đ", "Đồ uống", "🍹", Color.parseColor("#457B9D"), Color.parseColor("#1D3557"), R.drawable.img_bundau_tratac,
            sizesJson = FoodSizeHelper.sizesToJson(FoodSizeHelper.getDefaultSizes("Trà Tắc", "Đồ uống")),
            toppingsJson = FoodSizeHelper.toppingsToJson(FoodSizeHelper.getDefaultToppings("Trà Tắc", "Đồ uống"))
        ),

        // 5. Tiệm Trà Sữa & Ăn Vặt (4 món)
        Food(17, "Bánh Tráng Trộn Thập Cẩm", "Tiệm Trà Sữa & Ăn Vặt", 4.8, 220, "25.000đ", "Ăn vặt", "🥢", Color.parseColor("#F4A261"), Color.parseColor("#E76F51"), R.drawable.img_anvat_banhtrangtron,
            sizesJson = FoodSizeHelper.sizesToJson(FoodSizeHelper.getDefaultSizes("Bánh Tráng Trộn", "Ăn vặt")),
            toppingsJson = FoodSizeHelper.toppingsToJson(FoodSizeHelper.getDefaultToppings("Bánh Tráng Trộn", "Ăn vặt"))
        ),
        Food(18, "Mẹt Cá Viên Chiên Nước Mắm", "Tiệm Trà Sữa & Ăn Vặt", 4.9, 185, "45.000đ", "Ăn vặt", "🍢", Color.parseColor("#F4A261"), Color.parseColor("#E76F51"), R.drawable.img_anvat_metcavien,
            sizesJson = FoodSizeHelper.sizesToJson(FoodSizeHelper.getDefaultSizes("Cá Viên Chiên", "Ăn vặt")),
            toppingsJson = FoodSizeHelper.toppingsToJson(FoodSizeHelper.getDefaultToppings("Cá Viên Chiên", "Ăn vặt"))
        ),
        Food(19, "Trà Sữa Trân Châu Đường Đen", "Tiệm Trà Sữa & Ăn Vặt", 4.8, 160, "35.000đ", "Đồ uống", "🧋", Color.parseColor("#457B9D"), Color.parseColor("#1D3557"), R.drawable.img_anvat_trasuadentran,
            sizesJson = FoodSizeHelper.sizesToJson(FoodSizeHelper.getDefaultSizes("Trà Sữa Trân Châu Đường Đen", "Đồ uống")),
            toppingsJson = FoodSizeHelper.toppingsToJson(FoodSizeHelper.getDefaultToppings("Trà Sữa Trân Châu Đường Đen", "Đồ uống"))
        ),
        Food(20, "Khoai Tây Lắc Phô Mai", "Tiệm Trà Sữa & Ăn Vặt", 4.7, 130, "30.000đ", "Ăn vặt", "🍟", Color.parseColor("#F9C74F"), Color.parseColor("#F4A261"), R.drawable.img_anvat_khoaitaylac,
            sizesJson = FoodSizeHelper.sizesToJson(FoodSizeHelper.getDefaultSizes("Khoai Tây Lắc Phô Mai", "Ăn vặt")),
            toppingsJson = FoodSizeHelper.toppingsToJson(FoodSizeHelper.getDefaultToppings("Khoai Tây Lắc Phô Mai", "Ăn vặt"))
        ),

        // 6. Trà Sữa KOI Thé (4 món)
        Food(21, "Trà Sữa Trân Châu Hoàng Kim (Golden Bubble Milk Tea)", "Trà Sữa KOI Thé", 4.9, 310, "55.000đ", "Đồ uống", "🧋", Color.parseColor("#277DA1"), Color.parseColor("#1D3557"), R.drawable.img_koi_tranchauhoangkim,
            sizesJson = FoodSizeHelper.sizesToJson(FoodSizeHelper.getDefaultSizes("Trà Sữa Trân Châu Hoàng Kim", "Đồ uống")),
            toppingsJson = FoodSizeHelper.toppingsToJson(FoodSizeHelper.getDefaultToppings("Trà Sữa Trân Châu Hoàng Kim", "Đồ uống"))
        ),
        Food(22, "Trà Xanh Sữa (Green Milk Tea)", "Trà Sữa KOI Thé", 4.8, 175, "48.000đ", "Đồ uống", "🍵", Color.parseColor("#43AA8B"), Color.parseColor("#277DA1"), R.drawable.img_koi_traxanhsua,
            sizesJson = FoodSizeHelper.sizesToJson(FoodSizeHelper.getDefaultSizes("Trà Xanh Sữa", "Đồ uống")),
            toppingsJson = FoodSizeHelper.toppingsToJson(FoodSizeHelper.getDefaultToppings("Trà Xanh Sữa", "Đồ uống"))
        ),
        Food(23, "Hồng Trà Macchiato (Black Tea Macchiato)", "Trà Sữa KOI Thé", 4.9, 260, "52.000đ", "Đồ uống", "🥛", Color.parseColor("#277DA1"), Color.parseColor("#1D3557"), R.drawable.img_koi_hongtra_macchiato,
            sizesJson = FoodSizeHelper.sizesToJson(FoodSizeHelper.getDefaultSizes("Hồng Trà Macchiato", "Đồ uống")),
            toppingsJson = FoodSizeHelper.toppingsToJson(FoodSizeHelper.getDefaultToppings("Hồng Trà Macchiato", "Đồ uống"))
        ),
        Food(24, "Trà Sữa Khoai Môn (Taro Milk Tea)", "Trà Sữa KOI Thé", 4.8, 190, "62.000đ", "Đồ uống", "🧋", Color.parseColor("#9D4EDD"), Color.parseColor("#5A189A"), R.drawable.img_koi_trasuakhoaimon,
            sizesJson = FoodSizeHelper.sizesToJson(FoodSizeHelper.getDefaultSizes("Trà Sữa Khoai Môn", "Đồ uống")),
            toppingsJson = FoodSizeHelper.toppingsToJson(FoodSizeHelper.getDefaultToppings("Trà Sữa Khoai Môn", "Đồ uống"))
        )
    )

    private val _foods = mutableListOf<Food>().apply { addAll(DEFAULT_FOODS) }
    val FOODS: List<Food>
        get() = _foods

    val DEFAULT_RESTAURANTS = listOf(
        Restaurant(1, "Quán Phở Tuyệt", "Phở, Cơm, Mì • Quận 1", 4.8, "30-45 phút", "1.2 km", "Freeship đơn từ 50k", Color.parseColor("#F4A261"), Color.parseColor("#E76F51"), R.drawable.img_res_pho),
        Restaurant(2, "KFC Việt Nam", "Gà rán, Thức ăn nhanh • Quận 3", 4.9, "20-30 phút", "2.5 km", "Ưu đãi 20% combo", Color.parseColor("#E76F51"), Color.parseColor("#C1440E"), R.drawable.img_res_kfc),
        Restaurant(3, "Bánh mì Sài Gòn", "Bánh mì, Nước giải khát • Quận 10", 4.7, "15-25 phút", "0.8 km", "Bán chạy nhất", Color.parseColor("#F9C74F"), Color.parseColor("#F4A261"), R.drawable.img_res_banh_mi),
        Restaurant(4, "Bún Đậu Mắm Tôm A Chảnh", "Bún đậu, Nem rán, Chả cốm • Quận 5", 4.9, "20-35 phút", "1.5 km", "Tặng nước ngọt", Color.parseColor("#43AA8B"), Color.parseColor("#277DA1"), R.drawable.img_res_bun_dau),
        Restaurant(5, "Tiệm Trà Sữa & Ăn Vặt", "Đồ ăn vặt, Trà sữa • Quận 4", 4.8, "20-30 phút", "1.2 km", "Món mới cực ngon", Color.parseColor("#F4A261"), Color.parseColor("#E76F51"), R.drawable.img_nuoc_chanh),
        Restaurant(6, "Trà Sữa KOI Thé", "Trà sữa, Macchiato • Quận 7", 4.9, "15-25 phút", "1.8 km", "Freeship 0Đ", Color.parseColor("#277DA1"), Color.parseColor("#1D3557"), R.drawable.img_res_koi_the)
    )

    private val _restaurants = mutableListOf<Restaurant>().apply { addAll(DEFAULT_RESTAURANTS) }
    val RESTAURANTS: List<Restaurant>
        get() = _restaurants

    val KNOWN_FOOD_IMAGES = setOf(
        R.drawable.img_pho_bo,
        R.drawable.img_ga_ran,
        R.drawable.img_banh_mi,
        R.drawable.img_com_tam,
        R.drawable.img_mi_quang,
        R.drawable.img_nuoc_chanh,
        R.drawable.img_res_pho,
        R.drawable.img_res_kfc,
        R.drawable.img_res_banh_mi,
        R.drawable.img_res_bun_dau,
        R.drawable.img_res_koi_the,
        R.drawable.img_bundau_tala,
        R.drawable.img_bundau_thitluoc,
        R.drawable.img_bundau_nemchua,
        R.drawable.img_bundau_tratac,
        R.drawable.img_anvat_banhtrangtron,
        R.drawable.img_anvat_metcavien,
        R.drawable.img_anvat_trasuadentran,
        R.drawable.img_anvat_khoaitaylac,
        R.drawable.img_pho_dacthiet,
        R.drawable.img_pho_tailan,
        R.drawable.img_pho_gaxephay,
        R.drawable.img_pho_quaytrung,
        R.drawable.img_kfc_combogaran,
        R.drawable.img_kfc_burgerzinger,
        R.drawable.img_kfc_popcorn,
        R.drawable.img_kfc_eggtart,
        R.drawable.img_banhmi_thapcam,
        R.drawable.img_banhmi_heoquay,
        R.drawable.img_banhmi_chao,
        R.drawable.img_banhmi_caphesua,
        R.drawable.img_koi_tranchauhoangkim,
        R.drawable.img_koi_traxanhsua,
        R.drawable.img_koi_hongtra_macchiato,
        R.drawable.img_koi_trasuakhoaimon
    )

    fun isKnownFoodImage(resId: Int): Boolean {
        return resId in KNOWN_FOOD_IMAGES
    }

    /**
     * Tự động ánh xạ ảnh drawable chuẩn cho món ăn theo ID, tên món hoặc danh mục.
     */
    fun resolveFoodImage(id: Int, name: String, storedRes: Int = 0, category: String = ""): Int {
        val defByName = DEFAULT_FOODS.find { it.name.trim().equals(name.trim(), ignoreCase = true) }
        if (defByName != null && defByName.imageRes != 0) return defByName.imageRes

        val lower = name.lowercase()
        return when {
            lower.contains("bún đậu tá lả") -> R.drawable.img_bundau_tala
            lower.contains("chả cốm") -> R.drawable.img_bundau_thitluoc
            lower.contains("nem chua rán") -> R.drawable.img_bundau_nemchua
            lower.contains("trà tắc") -> R.drawable.img_bundau_tratac
            lower.contains("bánh tráng trộn") -> R.drawable.img_anvat_banhtrangtron
            lower.contains("cá viên") -> R.drawable.img_anvat_metcavien
            lower.contains("đường đen") -> R.drawable.img_anvat_trasuadentran
            lower.contains("khoai tây") -> R.drawable.img_anvat_khoaitaylac
            lower.contains("tái lăn") -> R.drawable.img_pho_tailan
            lower.contains("xé phay") -> R.drawable.img_pho_gaxephay
            lower.contains("quẩy") || lower.contains("trứng chần") -> R.drawable.img_pho_quaytrung
            lower.contains("phở") -> R.drawable.img_pho_dacthiet
            lower.contains("combo gà") -> R.drawable.img_kfc_combogaran
            lower.contains("burger") -> R.drawable.img_kfc_burgerzinger
            lower.contains("popcorn") -> R.drawable.img_kfc_popcorn
            lower.contains("egg tart") || lower.contains("bánh trứng") -> R.drawable.img_kfc_eggtart
            lower.contains("heo quay") -> R.drawable.img_banhmi_heoquay
            lower.contains("chảo") -> R.drawable.img_banhmi_chao
            lower.contains("cà phê") -> R.drawable.img_banhmi_caphesua
            lower.contains("bánh mì") -> R.drawable.img_banhmi_thapcam
            lower.contains("hoàng kim") -> R.drawable.img_koi_tranchauhoangkim
            lower.contains("trà xanh sữa") -> R.drawable.img_koi_traxanhsua
            lower.contains("macchiato") -> R.drawable.img_koi_hongtra_macchiato
            lower.contains("khoai môn") -> R.drawable.img_koi_trasuakhoaimon
            else -> {
                val defById = DEFAULT_FOODS.find { it.id == id }
                if (defById != null && defById.imageRes != 0) return defById.imageRes
                if (isKnownFoodImage(storedRes)) storedRes else R.drawable.img_pho_dacthiet
            }
        }
    }

    /**
     * Tự động ánh xạ ảnh drawable chuẩn cho nhà hàng theo ID, tên quán hoặc mô tả.
     * Luôn ưu tiên tên/từ khóa nhận diện nhà hàng chuẩn xác, chống nhầm lẫn do trùng ID cũ trong database.
     */
    fun resolveRestaurantImage(id: Int, name: String, storedRes: Int = 0, desc: String = ""): Int {
        val lower = "$name $desc".lowercase()
        return when {
            lower.contains("koi") -> R.drawable.img_res_koi_the
            lower.contains("bún đậu") || lower.contains("a chảnh") -> R.drawable.img_res_bun_dau
            lower.contains("kfc") || lower.contains("gà") -> R.drawable.img_res_kfc
            lower.contains("bánh mì") -> R.drawable.img_res_banh_mi
            lower.contains("phở") -> R.drawable.img_res_pho
            lower.contains("ăn vặt") -> R.drawable.img_nuoc_chanh
            else -> {
                val defByName = DEFAULT_RESTAURANTS.find { it.name.trim().equals(name.trim(), ignoreCase = true) }
                if (defByName != null && defByName.imageRes != 0) return defByName.imageRes

                val defById = DEFAULT_RESTAURANTS.find { it.id == id }
                if (defById != null && defById.imageRes != 0) return defById.imageRes

                if (isKnownFoodImage(storedRes)) storedRes else R.drawable.img_res_pho
            }
        }
    }

    /**
     * Tra cứu đường dẫn ảnh do admin upload theo foodId.
     */
    fun resolveFoodImageUri(foodId: Int, context: Context? = null): String? {
        val cached = _foods.find { it.id == foodId }?.imageUri
        if (!cached.isNullOrEmpty()) return cached
        if (context != null) {
            try {
                val db = DatabaseHelper.getInstance(context)
                val fromDb = db.getAllFoods().find { it.id == foodId }?.imageUri
                if (!fromDb.isNullOrEmpty()) return fromDb
            } catch (_: Throwable) {}
        }
        return null
    }

    /**
     * Giải mã ảnh an toàn chống OutOfMemoryError
     */
    fun decodeSampledBitmap(path: String, reqWidth: Int, reqHeight: Int): Bitmap? {
        return try {
            val options = BitmapFactory.Options().apply { inJustDecodeBounds = true }
            BitmapFactory.decodeFile(path, options)
            var inSampleSize = 1
            if (options.outHeight > reqHeight || options.outWidth > reqWidth) {
                val halfHeight = options.outHeight / 2
                val halfWidth = options.outWidth / 2
                while ((halfHeight / inSampleSize) >= reqHeight && (halfWidth / inSampleSize) >= reqWidth) {
                    inSampleSize *= 2
                }
            }
            val decodeOptions = BitmapFactory.Options().apply {
                this.inSampleSize = inSampleSize
                inPreferredConfig = Bitmap.Config.RGB_565
            }
            BitmapFactory.decodeFile(path, decodeOptions)
        } catch (e: Throwable) {
            e.printStackTrace()
            null
        }
    }

    fun loadFoodImage(
        imageView: ImageView,
        tvEmoji: TextView? = null,
        food: Food
    ) {
        val uploadPath = food.imageUri
        if (!uploadPath.isNullOrEmpty()) {
            val file = File(uploadPath)
            if (file.exists()) {
                try {
                    val bitmap = decodeSampledBitmap(file.absolutePath, 300, 300)
                    if (bitmap != null) {
                        imageView.setImageBitmap(bitmap)
                        imageView.visibility = View.VISIBLE
                        tvEmoji?.visibility = View.GONE
                        return
                    }
                } catch (_: Throwable) {}
            }
        }
        val res = resolveFoodImage(food.id, food.name, food.imageRes, food.category)
        if (res != 0) {
            imageView.setImageResource(res)
            imageView.visibility = View.VISIBLE
            tvEmoji?.visibility = View.GONE
        } else {
            imageView.visibility = View.GONE
            tvEmoji?.text = food.emoji
            tvEmoji?.visibility = View.VISIBLE
        }
    }

    fun loadCartItemImage(
        imageView: ImageView,
        tvEmoji: TextView? = null,
        item: CartItem
    ) {
        val uploadPath = item.imageUri
        if (!uploadPath.isNullOrEmpty()) {
            val file = File(uploadPath)
            if (file.exists()) {
                try {
                    val bitmap = decodeSampledBitmap(file.absolutePath, 300, 300)
                    if (bitmap != null) {
                        imageView.setImageBitmap(bitmap)
                        imageView.visibility = View.VISIBLE
                        tvEmoji?.visibility = View.GONE
                        return
                    }
                } catch (_: Throwable) {}
            }
        }
        val res = resolveFoodImage(item.foodId, item.name, item.imageRes, "")
        if (res != 0) {
            imageView.setImageResource(res)
            imageView.visibility = View.VISIBLE
            tvEmoji?.visibility = View.GONE
        } else {
            imageView.visibility = View.GONE
            tvEmoji?.text = item.emoji
            tvEmoji?.visibility = View.VISIBLE
        }
    }

    fun loadRestaurantImage(
        imageView: ImageView,
        bannerContainer: View? = null,
        restaurant: Restaurant
    ) {
        bindImageOrGradient(restaurant, imageView, bannerContainer)
    }

    fun bindImageOrGradient(
        restaurant: Restaurant,
        imageView: ImageView,
        bannerContainer: View? = null
    ) {
        val uploadPath = restaurant.imageUri
        if (!uploadPath.isNullOrEmpty()) {
            val file = File(uploadPath)
            if (file.exists()) {
                try {
                    val bitmap = decodeSampledBitmap(file.absolutePath, 600, 300)
                    if (bitmap != null) {
                        imageView.setImageBitmap(bitmap)
                        imageView.visibility = View.VISIBLE
                        return
                    }
                } catch (_: Throwable) {}
            }
        }

        val res = resolveRestaurantImage(restaurant.id, restaurant.name, restaurant.imageRes, restaurant.desc)
        if (res != 0) {
            imageView.setImageResource(res)
            imageView.visibility = View.VISIBLE
        } else {
            val bgStart = if (restaurant.bgColorStart != 0) restaurant.bgColorStart else Color.parseColor("#E63946")
            val bgEnd = if (restaurant.bgColorEnd != 0) restaurant.bgColorEnd else Color.parseColor("#C1121F")
            if (bannerContainer != null) {
                imageView.visibility = View.GONE
                val gradient = GradientDrawable(
                    GradientDrawable.Orientation.TL_BR,
                    intArrayOf(bgStart, bgEnd)
                )
                bannerContainer.background = gradient
            } else {
                imageView.setImageDrawable(
                    GradientDrawable(
                        GradientDrawable.Orientation.TL_BR,
                        intArrayOf(bgStart, bgEnd)
                    )
                )
                imageView.visibility = View.VISIBLE
            }
        }
    }

    var onFoodsChanged: (() -> Unit)? = null

    fun reloadFromDb(context: Context) {
        try {
            val db = DatabaseHelper.getInstance(context)
            val cats = db.getAllCategories()
            if (cats.isNotEmpty()) {
                _categories.clear()
                if (!cats.contains("Tất cả")) {
                    _categories.add("Tất cả")
                }
                _categories.addAll(cats.filter { it != "Tất cả" })
            }
            db.syncDefaultFoodSizesAndToppings()
            val foods = db.getAllFoods()
            if (foods.isNotEmpty()) {
                _foods.clear()
                _foods.addAll(foods.map { f ->
                    f.copy(imageRes = resolveFoodImage(f.id, f.name, f.imageRes, f.category))
                })
                foods.forEach { f ->
                    val c = f.category.trim()
                    if (c.isNotEmpty() && !_categories.any { it.equals(c, ignoreCase = true) }) {
                        _categories.add(c)
                    }
                }
            }
            val rests = db.getAllRestaurants()
            if (rests.isNotEmpty()) {
                _restaurants.clear()
                _restaurants.addAll(rests.map { r ->
                    r.copy(imageRes = resolveRestaurantImage(r.id, r.name, r.imageRes, r.desc))
                })
            }
            onFoodsChanged?.invoke()
        } catch (e: Throwable) {
            e.printStackTrace()
        }
    }
}
