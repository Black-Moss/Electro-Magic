package com.puffofficial.electromagic.data.lang;

import com.blackmoss.lazycat.lang.LazyCatLanguageProvider;
import com.puffofficial.electromagic.ElectroMagic;
import com.puffofficial.electromagic.registry.EMBlocks;
import com.puffofficial.electromagic.registry.EMCreativeTab;
import com.puffofficial.electromagic.registry.EMItems;
import net.minecraft.data.PackOutput;

public final class ZhCnProvider extends LazyCatLanguageProvider {
    public ZhCnProvider(PackOutput output) {
        super(output, ElectroMagic.MODID, "zh_cn");
    }

    @Override
    protected void addTranslations() {
        tooltip();
        research();
        jade();

        addCreativeModeTab(EMCreativeTab.ELECTRO_MAGIC.get(), "电子魔法");

//        addItem(EMItems.PLACEHOLDER_BATTERY, "占位电池");
        addItem(EMItems.ELECTRIC_SCRIBING_TOOLS, "电子笔与墨");
//        addItem(EMItems.ELECTRIC_DRILL, "电钻");
//        addItem(EMItems.ELECTRIC_SAW, "电锯");
//        addItem(EMItems.ELEMENTAL_DRILL, "岩芯电钻");
//        addItem(EMItems.ELEMENTAL_SAW, "溪流电锯");
        addItem(EMItems.COARSE_CONDENSATION_CORE, "粗制凝析芯");
        addItem(EMItems.FINE_CONDENSATION_CORE, "精制凝析芯");
        addItem(EMItems.DEEP_CONDENSATION_CORE, "深邃凝析芯");

        addBlock(EMBlocks.NODE_SIPHON, "节点虹吸器");
    }

    private void tooltip() {
        addTooltip("energy_stored", "§7存储能源：%s/%s");
        addTooltip("energy_per_operation", "§7每次操作能耗：%s");
        addTooltip("energy_per_tick_special_operation", "§7每次特殊操作耗时：%s");
        addTooltip("energy_special_operation", "§7每次特殊操作能耗：%s");
        addTooltip("core_template", "§7剩余模板额度：%s/%s");
        addTooltip("core_flux", "§7积存咒波：%s/%s");
        addTooltip("core_flux_per_vis", "§7每抽取 1 vis 生成咒波：%s");
        addTooltip("core_spent", "§c模板已耗尽，此芯已成乏芯");
    }

    private void research() {
        addResearchCategory("electromagic", "电子魔法");
        addResearch("base_electromagic", "灵气与电力",
                "我当然可以说灵气和电力是不同的东西，但如果我试图将它们统一为一个呢？" +
                        "<BR>如果它解锁了新的能源生产方法呢？用电力代替灵气，反之亦然？",
                "虽然灵气和电力是完全不同的东西，但它们具有相同的性质，只是在使用方法上有所不同。" +
                        "<BR>我应该试着把灵气转化为电力。");
    }

    private void jade() {
        add("config.jade.plugin_electromagic.node_siphon", "节点虹吸器");

        add("config.jade.plugin_electromagic.node_siphon.current_output", "能源输出：%s");
        add("config.jade.plugin_electromagic.node_siphon.energy_for_processing", "加工用能：%s");
    }
}