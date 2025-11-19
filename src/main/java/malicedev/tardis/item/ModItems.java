package malicedev.tardis.item;

import malicedev.tardis.item.sonicscrewdriver.SonicScrewdriverItem;
import net.minecraft.core.item.Item;
import turniplabs.halplibe.helper.ItemBuilder;
import static malicedev.tardis.Main.itemId;
public class ModItems {
	private ModItems() {} // Makes it impossible to accidentally call 'new ModItems()'
	public static Item SonicScrewdriver;

	public static void init() {

		SonicScrewdriver = new ItemBuilder(malicedev.tardis.Main.MOD_ID)
			.setStackSize(64)
			.build(new SonicScrewdriverItem("sonic_screwdriver", "tardis:item/sonic_screwdriver",itemId++));

	}
}

