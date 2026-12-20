/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2026<p>
 * <p>
 * All rights reserved.<p>
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery<p>
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.common.constellation.level.event;

import hellfirepvp.astralsorcery.common.config.server.GeneralConfig;
import hellfirepvp.astralsorcery.common.constellation.level.LevelSkyContext;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on GitHub.
 * Class: LunarEclipseEvent
 * Created by HellFirePvP
 * Date: 07.09.2026 / 10:00
 */
public class LunarEclipseEvent extends CelestialEvent {

    private boolean active = false;
    private boolean dayOfEvent = false;
    private int prevEventTick = 0;
    private int eventTick = 0;

    @Override
    public void tick(Level world, RandomSource rand, LevelSkyContext ctx) {
        int suggestedDayLength;
        for (int i = 0; i < 12 + rand.nextInt(12); ++i) {
            rand.nextLong();
        }
        int halfTime = this.getEventDuration() / 2;
        int offset = -40;
        int repeat = 40;
        long wTime = world.getDayTime();
        int lunarTime = (int)((wTime - (long)(offset * (suggestedDayLength = ((Integer)GeneralConfig.CONFIG.dayLength.get()).intValue()))) % (long)(repeat * suggestedDayLength));
        this.dayOfEvent = lunarTime >= 0 && lunarTime < suggestedDayLength;
        int midLOffset = Math.round((float)suggestedDayLength * 0.75f);
        if (lunarTime > midLOffset - halfTime && lunarTime < midLOffset + halfTime) {
            this.active = true;
            this.prevEventTick = this.eventTick;
            this.eventTick = lunarTime - (midLOffset - halfTime);
        } else {
            this.active = false;
            this.prevEventTick = 0;
            this.eventTick = 0;
        }
    }

    @Override
    public boolean isActiveNow() {
        return this.active;
    }

    @Override
    public boolean isActiveDay() {
        return this.dayOfEvent;
    }

    @Override
    public float getEffectTick(float pTicks) {
        return this.prevEventTick + ((this.eventTick - this.prevEventTick) * pTicks);
    }

    @Override
    public long getSeedModifier() {
        return 0xA595C3B735D5BFB9L;
    }

    public int getEventDuration() {
        return GeneralConfig.CONFIG.dayLength.get() / 4;
    }
}
