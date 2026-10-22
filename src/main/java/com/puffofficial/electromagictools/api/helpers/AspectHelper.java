package com.puffofficial.electromagictools.api.helpers;

import com.leclowndu93150.thaumaturge.api.aspect.IAspect;
import net.minecraft.core.Holder;

import java.util.List;

public class AspectHelper {
    public static int getAspectComplexity(Holder<IAspect> aspect) {
        List<Holder<IAspect>> aspects = aspect.value().components();
        int totalComplexity = 0;

        if (aspect.value().isPrimal()) {
            return 1;
        }

        for (Holder<IAspect> aspectComponent : aspects) {
            if (aspectComponent.value().isPrimal()) {
                totalComplexity = totalComplexity + 1;
            } else {
                int complexAspectComplexity = getAspectComplexity(aspect);
                totalComplexity = totalComplexity + complexAspectComplexity;
            }
        }
        return totalComplexity;
    }
}
