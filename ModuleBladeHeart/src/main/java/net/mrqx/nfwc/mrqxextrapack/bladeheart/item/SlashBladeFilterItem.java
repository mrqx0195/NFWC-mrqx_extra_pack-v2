package net.mrqx.nfwc.mrqxextrapack.bladeheart.item;

import dev.latvian.mods.itemfilters.item.StringValueData;
import dev.latvian.mods.itemfilters.item.StringValueFilterItem;
import mods.flammpfeil.slashblade.capability.slashblade.ISlashBladeState;
import mods.flammpfeil.slashblade.item.ItemSlashBlade;
import mods.flammpfeil.slashblade.item.SwordType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraftforge.registries.ForgeRegistries;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * <b>支持属性：</b>
 * <ul>
 *   <li>{@code name} - 刀的翻译键（仅支持 {@code =} 运算符）</li>
 *   <li>{@code proud_soul} - 荣耀之魂数量</li>
 *   <li>{@code kill} - 击杀数</li>
 *   <li>{@code refine} - 精炼等级</li>
 *   <li>{@code enchantment} - 附魔，值格式为 {@code 命名空间:名称:等级}（如 {@code minecraft:sharpness:5}）</li>
 *   <li>{@code type} - 刀类型（如 {@code bewitched}、{@code sealed}、{@code broken}，仅支持 {@code =}）</li>
 * </ul>
 * <b>支持运算符：</b>{@code =}、{@code >=}、{@code <=}、{@code >}、{@code <}
 * <p>
 * <b>示例：</b>{@code proud_soul >= 1000; kill >= 500; type = bewitched}
 */
public class SlashBladeFilterItem extends StringValueFilterItem {
    private static final Pattern CONDITION_PATTERN = Pattern.compile("^([a-z_]+)\\s*(>=|<=|>|<|=)\\s*(.+)$");
    
    @Override
    public StringValueData<?> createData(ItemStack itemStack) {
        return new BladeCheckData(itemStack);
    }
    
    @Override
    public boolean filter(ItemStack filter, ItemStack stack) {
        if (stack.isEmpty()) {
            return false;
        }
        if (!stack.getCapability(ItemSlashBlade.BLADESTATE).isPresent()) {
            return false;
        }
        ISlashBladeState state = stack.getCapability(ItemSlashBlade.BLADESTATE)
            .orElseThrow(NullPointerException::new);
        BladeCheckData data = this.getStringValueData(filter);
        SlashBladeCheckList checks = data.getValue();
        if (checks == null || checks.checks.isEmpty()) {
            return false;
        }
        boolean result = true;
        for (SlashBladeCheck check : checks.checks) {
            if (check == null) {
                result = false;
                continue;
            }
            switch (check.property) {
                case "name":
                    result &= check.mode == 0 && state.getTranslationKey().equals(check.value);
                    break;
                case "proud_soul":
                    result &= compareInt(state.getProudSoulCount(), parseInt(check.value), check.mode);
                    break;
                case "kill":
                    result &= compareInt(state.getKillCount(), parseInt(check.value), check.mode);
                    break;
                case "refine":
                    result &= compareInt(state.getRefine(), parseInt(check.value), check.mode);
                    break;
                case "enchantment":
                    result &= checkEnchantment(stack, check.value, check.mode);
                    break;
                case "type":
                    result &= check.mode == 0 && checkSwordType(stack, check.value);
                    break;
                default:
                    result = false;
            }
        }
        return result;
    }
    
    @Override
    public String getHelpKey() {
        return "item.mrqx_blade_heart.slashblade_filter.help_text";
    }
    
    private static boolean compareInt(int actual, int expected, int mode) {
        return switch (mode) {
            case 0 -> actual == expected;
            case 1 -> actual >= expected;
            case 2 -> actual <= expected;
            case 3 -> actual > expected;
            case 4 -> actual < expected;
            default -> false;
        };
    }
    
    private static boolean checkEnchantment(ItemStack stack, String value, int mode) {
        String[] parts = value.split(":");
        if (parts.length < 2) {
            return false;
        }
        String enchantId = parts[0] + ":" + parts[1];
        int level = parts.length >= 3 ? parseInt(parts[2]) : 1;
        Enchantment enchantment = ForgeRegistries.ENCHANTMENTS.getValue(ResourceLocation.tryParse(enchantId));
        if (enchantment == null) {
            return false;
        }
        int actualLevel = stack.getEnchantmentLevel(enchantment);
        return compareInt(actualLevel, level, mode);
    }
    
    private static boolean checkSwordType(ItemStack stack, String value) {
        try {
            SwordType type = SwordType.valueOf(value.toUpperCase());
            Set<SwordType> types = SwordType.from(stack);
            return types.contains(type);
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
    
    private static int parseInt(String s) {
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
    
    private static int operation2Mode(String op) {
        return switch (op) {
            case "=" -> 0;
            case ">=" -> 1;
            case "<=" -> 2;
            case ">" -> 3;
            case "<" -> 4;
            default -> -1;
        };
    }
    
    private static String mode2Operation(int mode) {
        return switch (mode) {
            case 1 -> ">=";
            case 2 -> "<=";
            case 3 -> ">";
            case 4 -> "<";
            default -> "=";
        };
    }
    
    public static class SlashBladeCheck {
        public String property = "";
        public String value = "";
        public int mode;
    }
    
    public static class SlashBladeCheckList {
        public List<SlashBladeCheck> checks = new ArrayList<>();
    }
    
    public static class BladeCheckData extends StringValueData<SlashBladeCheckList> {
        
        public BladeCheckData(ItemStack is) {
            super(is);
        }
        
        @Nullable
        @Override
        protected SlashBladeCheckList fromString(String s) {
            if (s.isBlank()) {
                return null;
            }
            String[] parts = s.split(";");
            SlashBladeCheckList checkList = new SlashBladeCheckList();
            for (String part : parts) {
                if (part.isBlank()) {
                    continue;
                }
                Matcher matcher = CONDITION_PATTERN.matcher(part.trim());
                if (!matcher.matches()) {
                    continue;
                }
                SlashBladeCheck check = new SlashBladeCheck();
                check.property = matcher.group(1);
                String op = matcher.group(2);
                check.value = matcher.group(3).trim();
                check.mode = operation2Mode(op);
                if (check.mode == -1) {
                    continue;
                }
                checkList.checks.add(check);
            }
            return checkList.checks.isEmpty() ? null : checkList;
        }
        
        @Override
        protected String toString(@Nullable SlashBladeCheckList checkList) {
            if (checkList == null || checkList.checks.isEmpty()) {
                return "";
            }
            StringBuilder builder = new StringBuilder();
            boolean first = true;
            for (SlashBladeCheck check : checkList.checks) {
                if (!first) {
                    builder.append(";");
                }
                builder.append(check.property);
                builder.append(mode2Operation(check.mode));
                builder.append(check.value);
                first = false;
            }
            return builder.toString();
        }
    }
}
