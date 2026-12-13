package com.ute.cuuhotulanh.ui.home

import android.annotation.SuppressLint
import androidx.arch.core.executor.ArchTaskExecutor
import androidx.arch.core.executor.TaskExecutor
import androidx.lifecycle.Observer
import com.ute.cuuhotulanh.util.IngredientTranslator
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import java.io.File

class HomeViewModelTest {

    private val translator = IngredientTranslator(
        linkedMapOf(
            "trung" to "egg",
            "ca chua" to "tomato",
            "hanh" to "onion",
            "hanh tay" to "onion",
            "toi" to "garlic",
            "thit ga" to "chicken",
            "thit bo" to "beef",
            "rau muong" to "water spinach",
            "dau phu" to "tofu",
            "ca rot" to "carrot",
            "khoai tay" to "potato",
            "nam" to "mushroom",
            "sua" to "milk",
            "bo" to "butter",
            "gao" to "rice",
            "tom" to "shrimp",
            "muc" to "squid"
        )
    )

    private lateinit var viewModel: HomeViewModel

    @SuppressLint("RestrictedApi")
    @Before
    fun setUp() {
        ArchTaskExecutor.getInstance().setDelegate(object : TaskExecutor() {
            override fun executeOnDiskIO(runnable: Runnable) = runnable.run()
            override fun postToMainThread(runnable: Runnable) = runnable.run()
            override fun isMainThread(): Boolean = true
        })
        viewModel = HomeViewModel()
    }

    @SuppressLint("RestrictedApi")
    @After
    fun tearDown() {
        ArchTaskExecutor.getInstance().setDelegate(null)
    }

    // --- TC-F01-01 & TC-F01-02: Thêm nguyên liệu hợp lệ ---

    @Test
    fun addChip_validIngredients_addsToLiveData_tcF01_01_02() {
        val r1 = viewModel.addChip("Trứng", translator)
        val r2 = viewModel.addChip("Cà chua", translator)

        assertEquals(AddChipResult.Added("Trứng"), r1)
        assertEquals(AddChipResult.Added("Cà chua"), r2)
        assertEquals(listOf("Trứng", "Cà chua"), viewModel.chips.value)
    }

    // --- TC-F01-03: Chống trùng lặp không phân biệt hoa thường (BR-02) ---

    @Test
    fun addChip_caseInsensitiveDuplicate_doesNotAddSecondChip_tcF01_03() {
        viewModel.addChip("Trứng", translator)

        val duplicateResult = viewModel.addChip("trứng", translator)

        assertTrue(duplicateResult is AddChipResult.Duplicate)
        assertEquals(listOf("Trứng"), viewModel.chips.value)
    }

    // --- TC-F01-04: Chuỗi rỗng hoặc toàn khoảng trắng (BR-01) ---

    @Test
    fun addChip_blankOrEmpty_returnsInvalidAndDoesNotAdd_tcF01_04() {
        assertTrue(viewModel.addChip("", translator) is AddChipResult.Invalid)
        assertTrue(viewModel.addChip("    ", translator) is AddChipResult.Invalid)
        assertTrue(viewModel.chips.value.orEmpty().isEmpty())
    }

    // --- TC-F01-05: Xóa chip bằng nút X (BR-03) ---

    @Test
    fun removeChip_removesTargetAndKeepsOthers_tcF01_05() {
        viewModel.addChip("Trứng", translator)
        viewModel.addChip("Cà chua", translator)

        assertTrue(viewModel.removeChip("Trứng"))
        assertEquals(listOf("Cà chua"), viewModel.chips.value)
        assertFalse(viewModel.removeChip("Không tồn tại"))
    }

    // --- TC-F01-06: Thêm nhiều nguyên liệu liên tiếp đúng thứ tự ---

    @Test
    fun addChip_multipleSequential_preservesInsertionOrder_tcF01_06() {
        viewModel.addChip("Trứng", translator)
        viewModel.addChip("Cà chua", translator)
        viewModel.addChip("Hành", translator)

        assertEquals(listOf("Trứng", "Cà chua", "Hành"), viewModel.chips.value)
    }

    // --- TC-F01-07: Validate tên bằng Validators.validateName (P1) ---

    @Test
    fun addChip_invalidCharactersOrLength_rejectedByValidators_tcF01_07() {
        assertTrue(viewModel.addChip("A", translator) is AddChipResult.Invalid)
        assertTrue(viewModel.addChip("Trứng 123", translator) is AddChipResult.Invalid)
        assertTrue(viewModel.addChip("Cà@chua", translator) is AddChipResult.Invalid)
        assertTrue(viewModel.addChip("a".repeat(51), translator) is AddChipResult.Invalid)
        assertTrue(viewModel.chips.value.orEmpty().isEmpty())
    }

    // --- TC-F01-08: Chống trùng lặp theo khóa chuẩn hóa từ IngredientTranslator.normalize (P2, BR-24) ---

    @Test
    fun addChip_normalizedKeyDuplicates_areBlocked_tcF01_08() {
        assertEquals(AddChipResult.Added("Trứng"), viewModel.addChip("Trứng", translator))
        assertTrue(viewModel.addChip("trung", translator) is AddChipResult.Duplicate)

        assertEquals(AddChipResult.Added("Cà chua"), viewModel.addChip("Cà chua", translator))
        assertTrue(viewModel.addChip("quả cà chua", translator) is AddChipResult.Duplicate)
        assertTrue(viewModel.addChip("  CA   CHUA  ", translator) is AddChipResult.Duplicate)

        assertEquals(AddChipResult.Added("Rau muống"), viewModel.addChip("Rau muống", translator))
        assertTrue(viewModel.addChip("bó rau muống", translator) is AddChipResult.Duplicate)

        assertEquals(AddChipResult.Added("Đậu phụ"), viewModel.addChip("Đậu phụ", translator))
        assertTrue(viewModel.addChip("dau phu", translator) is AddChipResult.Duplicate)

        assertEquals(listOf("Trứng", "Cà chua", "Rau muống", "Đậu phụ"), viewModel.chips.value)
    }

    // --- TC-F01-09: Giới hạn tối đa 15 chip nguyên liệu (BR-23) ---

    @Test
    fun addChip_max15Limit_blocks16thAndAllowsAfterRemoval_tcF01_09() {
        val sixteenIngredients = listOf(
            "Trứng", "Cà chua", "Hành", "Hành tây", "Tỏi",
            "Thịt gà", "Thịt bò", "Rau muống", "Đậu phụ", "Cà rốt",
            "Khoai tây", "Nấm", "Sữa", "Bơ", "Gạo",
            "Tôm"
        )

        sixteenIngredients.take(HomeViewModel.MAX_CHIPS).forEach { name ->
            val result = viewModel.addChip(name, translator)
            assertTrue("Mong đợi thêm thành công '$name'", result is AddChipResult.Added)
        }
        assertEquals(15, viewModel.chips.value?.size)

        val sixteenthResult = viewModel.addChip(sixteenIngredients[15], translator)
        assertTrue(sixteenthResult is AddChipResult.LimitReached)
        assertEquals(15, viewModel.chips.value?.size)

        // Sau khi xóa 1 chip, có thể thêm lại chip mới
        assertTrue(viewModel.removeChip("Gạo"))
        val afterRemoveResult = viewModel.addChip("Tôm", translator)
        assertTrue(afterRemoveResult is AddChipResult.Added)
        assertEquals(15, viewModel.chips.value?.size)
        assertTrue("Tôm" in viewModel.chips.value.orEmpty())
    }

    // --- TC-F01-10: Nguyên liệu ngoài từ điển vẫn thêm chip + cảnh báo nhẹ (BR-24) ---

    @Test
    fun addChip_unknownDictionaryIngredient_addsChipWithMildWarning_tcF01_10() {
        val result = viewModel.addChip("Bông điên điển", translator)

        assertTrue(result is AddChipResult.AddedWithWarning)
        val warningResult = result as AddChipResult.AddedWithWarning
        assertEquals("Bông điên điển", warningResult.chip)
        assertTrue(warningResult.warning.isNotBlank())
        assertEquals(listOf("Bông điên điển"), viewModel.chips.value)
    }

    // --- TC-F04-01 → TC-F04-04: Nút "Tìm món ăn" & tóm tắt BR-05 ---

    @Test
    fun resolveSearchAction_withThreeChips_navigatesWithIngredients_tcF04_01() {
        viewModel.addChip("Trứng", translator)
        viewModel.addChip("Cà chua", translator)
        viewModel.addChip("Hành", translator)

        val action = viewModel.resolveSearchAction(hasFridgeIngredients = false)

        assertEquals(
            HomeSearchAction.NavigateToRecipeList(listOf("Trứng", "Cà chua", "Hành")),
            action
        )
        assertEquals(
            "Với Trứng, Cà chua, Hành",
            HomeViewModel.formatIngredientsSummary((action as HomeSearchAction.NavigateToRecipeList).ingredients)
        )
    }

    @Test
    fun resolveSearchAction_zeroChipsWithNonEmptyFridge_navigatesUsingFridge_tcF04_02() {
        val action = viewModel.resolveSearchAction(hasFridgeIngredients = true)

        assertEquals(HomeSearchAction.NavigateToRecipeList(emptyList()), action)
        assertEquals(
            "Với nguyên liệu trong tủ lạnh của bạn",
            HomeViewModel.formatIngredientsSummary((action as HomeSearchAction.NavigateToRecipeList).ingredients)
        )
    }

    @Test
    fun resolveSearchAction_moreThanThreeChips_navigatesAndFormatsEllipsis_tcF04_03() {
        listOf("Trứng", "Cà chua", "Hành", "Tỏi", "Thịt gà").forEach {
            viewModel.addChip(it, translator)
        }

        val action = viewModel.resolveSearchAction(hasFridgeIngredients = true)

        assertEquals(
            HomeSearchAction.NavigateToRecipeList(listOf("Trứng", "Cà chua", "Hành", "Tỏi", "Thịt gà")),
            action
        )
        assertEquals(
            "Với Trứng, Cà chua, Hành,...",
            HomeViewModel.formatIngredientsSummary((action as HomeSearchAction.NavigateToRecipeList).ingredients)
        )
    }

    @Test
    fun resolveSearchAction_zeroChipsAndEmptyFridge_showsWarningWithoutNavigation_tcF04_04() {
        val action = viewModel.resolveSearchAction(hasFridgeIngredients = false)

        assertEquals(
            HomeSearchAction.ShowEmptyWarning("Hãy nhập hoặc thêm nguyên liệu vào tủ"),
            action
        )
    }

    // --- TC-F18-05 & TC-F18-06 (BR-22b): Giữ danh sách chip qua Back / xoay màn hình ---

    @Test
    fun chipsLiveData_replaysSavedChipsOnReObserve_simulatingBackAndRotation_tcF18_05_06() {
        viewModel.addChip("Trứng", translator)
        viewModel.addChip("Cà chua", translator)

        // Giả lập onDestroyView -> quay lại onViewCreated (đăng ký observer mới)
        val restoredChips = mutableListOf<List<String>>()
        val observer = Observer<List<String>> { restoredChips.add(it) }
        viewModel.chips.observeForever(observer)
        try {
            assertEquals(listOf(listOf("Trứng", "Cà chua")), restoredChips)

            // Xóa 1 chip sau khi quay lại -> LiveData tiếp tục cập nhật chính xác
            viewModel.removeChip("Trứng")
            assertEquals(listOf("Cà chua"), restoredChips.last())
        } finally {
            viewModel.chips.removeObserver(observer)
        }
    }

    // --- TC-F03-01, TC-F03-02 & dọn hard-code sai "Có 3 nguyên liệu" trên layout ---

    @Test
    fun homeLayouts_haveAddToFridgeButtonAndNoHardcodedWrongStatusText_tcF03_01() {
        val homeLayoutFile = listOf(
            File("src/main/res/layout/fragment_home.xml"),
            File("app/src/main/res/layout/fragment_home.xml")
        ).firstOrNull { it.exists() }
        assertTrue("Không tìm thấy fragment_home.xml", homeLayoutFile != null)
        val homeXml = homeLayoutFile!!.readText(Charsets.UTF_8)
        assertTrue(homeXml.contains("android:id=\"@+id/addIngredientsToFridge\""))
        assertTrue(homeXml.contains("@string/home_home_text_4"))
        val stringsFile = listOf(
            File("src/main/res/values/strings.xml"),
            File("app/src/main/res/values/strings.xml")
        ).first { it.exists() }
        assertTrue(stringsFile.readText(Charsets.UTF_8).contains(">+ Thêm nguyên liệu vào tủ</string>"))

        val itemRecipeFile = listOf(
            File("src/main/res/layout/item_recipe.xml"),
            File("app/src/main/res/layout/item_recipe.xml")
        ).firstOrNull { it.exists() }
        assertTrue("Không tìm thấy item_recipe.xml", itemRecipeFile != null)
        val itemRecipeXml = itemRecipeFile!!.readText(Charsets.UTF_8)
        assertFalse(
            "Không được hard-code android:text=\"Có 3 nguyên liệu\" trong item_recipe.xml",
            itemRecipeXml.contains("android:text=\"Có 3 nguyên liệu\"")
        )
    }
}
