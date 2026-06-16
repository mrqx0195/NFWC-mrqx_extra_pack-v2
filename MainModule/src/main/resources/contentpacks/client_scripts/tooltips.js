/**
 * This code is based on the original work from No-Flesh-Within-Chest by Go-Camping.
 *
 * Original source: Go-Camping/No-Flesh-Within-Chest/.../item_tooltips.js
 * @see {@link "https://github.com/Go-Camping/No-Flesh-Within-Chest/blob/main/kubejs/client_scripts/item_tooltips.js"}
 *
 * @license GPL v3.0
 *
 * @author Go-Camping
 */
ItemEvents.tooltip((tooltip) => {
    tooltip.addAdvanced('biomancy:healing_additive', (item, advanced, text) => {
        text.add(Text.gray(Text.translatable("mrqx_extra_pack.tooltips.healing_additive.1")))
        text.add(Text.gray(Text.translatable("mrqx_extra_pack.tooltips.healing_additive.2")))
        text.add(Text.gray(Text.translatable("mrqx_extra_pack.tooltips.healing_additive.3")))
    })
})