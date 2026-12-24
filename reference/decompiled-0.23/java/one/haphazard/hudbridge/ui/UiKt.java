package one.haphazard.hudbridge.ui;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import one.haphazard.hudbridge.hud.HudDirection;

/* compiled from: Ui.kt */
@Metadata(d1 = {"\u0000l\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0005\u001a5\u0010\b\u001a\u00020\t*\u00020\u00062\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\r\u001a\u00020\u0005¢\u0006\u0002\u0010\u000e\u001a0\u0010\u0013\u001a\u00020\u0014*\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u001b\u001a$\u0010\u001c\u001a\u00020\u0014*\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u0005\u001aC\u0010\u001d\u001a\u00020\u001e*\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\u001f\u001a\u00020\u00052\b\b\u0002\u0010 \u001a\u00020\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010!\u001a#\u0010\"\u001a\u00020\u001e*\u00020\u00062\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020$0#\"\u00020$¢\u0006\u0002\u0010%\u001a\u001a\u0010&\u001a\u00020'*\u00020\u001e2\u0006\u0010(\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u0005\u001a\u001e\u0010*\u001a\u00020'*\u00020$2\b\b\u0002\u0010+\u001a\u00020\u00182\b\b\u0002\u0010,\u001a\u00020\u0005\u001a\u001a\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010.2\u0006\u0010/\u001a\u00020\u0005\u001a\u000e\u00100\u001a\u00020\u00012\u0006\u00101\u001a\u000202\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u00063"}, d2 = {"OK", "", "WARN", "OFF", "dp", "", "Landroid/content/Context;", "v", "box", "Landroid/graphics/drawable/GradientDrawable;", "fill", "radiusDp", "stroke", "strokeDp", "(Landroid/content/Context;IILjava/lang/Integer;I)Landroid/graphics/drawable/GradientDrawable;", "CONDENSED", "Landroid/graphics/Typeface;", "getCONDENSED", "()Landroid/graphics/Typeface;", "label", "Landroid/widget/TextView;", "s", "", "sizeSp", "", "color", "bold", "", "condensed", "card", "Landroid/widget/LinearLayout;", "padH", "padV", "(Landroid/content/Context;IIIILjava/lang/Integer;)Landroid/widget/LinearLayout;", "row", "", "Landroid/view/View;", "(Landroid/content/Context;[Landroid/view/View;)Landroid/widget/LinearLayout;", "gap", "", "c", "dpv", "weight", "w", "leftDp", "fmtDistance", "Lkotlin/Pair;", "m", "dirWords", "d", "Lone/haphazard/hudbridge/hud/HudDirection;", "app_debug"}, k = 2, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class UiKt {
    private static final Typeface CONDENSED;
    public static final String OFF = "○";
    public static final String OK = "●";
    public static final String WARN = "▲";

    /* compiled from: Ui.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HudDirection.values().length];
            try {
                iArr[HudDirection.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[HudDirection.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[HudDirection.SLIGHT_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[HudDirection.SLIGHT_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[HudDirection.SHARP_LEFT.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[HudDirection.SHARP_RIGHT.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[HudDirection.UTURN_LEFT.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr[HudDirection.UTURN_RIGHT.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr[HudDirection.STRAIGHT.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr[HudDirection.FINISH.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            try {
                iArr[HudDirection.TUNNEL.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
            }
            try {
                iArr[HudDirection.TOLL.ordinal()] = 12;
            } catch (NoSuchFieldError e12) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final int dp(Context $this$dp, int v) {
        Intrinsics.checkNotNullParameter($this$dp, "<this>");
        return (int) ((v * $this$dp.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static final GradientDrawable box(Context $this$box, int fill, int radiusDp, Integer stroke, int strokeDp) {
        Intrinsics.checkNotNullParameter($this$box, "<this>");
        GradientDrawable $this$box_u24lambda_u240 = new GradientDrawable();
        $this$box_u24lambda_u240.setColor(fill);
        $this$box_u24lambda_u240.setCornerRadius(dp($this$box, radiusDp));
        if (stroke != null) {
            $this$box_u24lambda_u240.setStroke(dp($this$box, strokeDp), stroke.intValue());
        }
        return $this$box_u24lambda_u240;
    }

    public static /* synthetic */ GradientDrawable box$default(Context context, int i, int i2, Integer num, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            num = null;
        }
        if ((i4 & 8) != 0) {
            i3 = 2;
        }
        return box(context, i, i2, num, i3);
    }

    static {
        Typeface create = Typeface.create("sans-serif-condensed", 1);
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        CONDENSED = create;
    }

    public static final Typeface getCONDENSED() {
        return CONDENSED;
    }

    public static /* synthetic */ TextView label$default(Context context, CharSequence charSequence, float f, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            f = 14.0f;
        }
        if ((i2 & 4) != 0) {
            i = C.MUTED;
        }
        if ((i2 & 8) != 0) {
            z = false;
        }
        return label(context, charSequence, f, i, z);
    }

    public static final TextView label(Context $this$label, CharSequence s, float sizeSp, int color, boolean bold) {
        Intrinsics.checkNotNullParameter($this$label, "<this>");
        Intrinsics.checkNotNullParameter(s, "s");
        TextView $this$label_u24lambda_u241 = new TextView($this$label);
        $this$label_u24lambda_u241.setText(s);
        $this$label_u24lambda_u241.setTextSize(sizeSp);
        $this$label_u24lambda_u241.setTextColor(color);
        if (bold) {
            $this$label_u24lambda_u241.setTypeface(Typeface.create("sans-serif-medium", 0));
        }
        return $this$label_u24lambda_u241;
    }

    public static /* synthetic */ TextView condensed$default(Context context, CharSequence charSequence, float f, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = C.TEXT;
        }
        return condensed(context, charSequence, f, i);
    }

    public static final TextView condensed(Context $this$condensed, CharSequence s, float sizeSp, int color) {
        Intrinsics.checkNotNullParameter($this$condensed, "<this>");
        Intrinsics.checkNotNullParameter(s, "s");
        TextView $this$condensed_u24lambda_u242 = new TextView($this$condensed);
        $this$condensed_u24lambda_u242.setText(s);
        $this$condensed_u24lambda_u242.setTextSize(sizeSp);
        $this$condensed_u24lambda_u242.setTextColor(color);
        $this$condensed_u24lambda_u242.setTypeface(CONDENSED);
        return $this$condensed_u24lambda_u242;
    }

    public static /* synthetic */ LinearLayout card$default(Context context, int i, int i2, int i3, int i4, Integer num, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = C.CARD;
        }
        int i6 = (i5 & 2) != 0 ? 16 : i2;
        int i7 = (i5 & 4) != 0 ? 16 : i3;
        if ((i5 & 8) != 0) {
            i4 = 14;
        }
        int i8 = i4;
        if ((i5 & 16) != 0) {
            num = null;
        }
        return card(context, i, i6, i7, i8, num);
    }

    public static final LinearLayout card(Context $this$card, int fill, int radiusDp, int padH, int padV, Integer stroke) {
        Intrinsics.checkNotNullParameter($this$card, "<this>");
        LinearLayout $this$card_u24lambda_u243 = new LinearLayout($this$card);
        $this$card_u24lambda_u243.setOrientation(1);
        $this$card_u24lambda_u243.setBackground(box$default($this$card, fill, radiusDp, stroke, 0, 8, null));
        $this$card_u24lambda_u243.setPadding(dp($this$card, padH), dp($this$card, padV), dp($this$card, padH), dp($this$card, padV));
        return $this$card_u24lambda_u243;
    }

    public static final LinearLayout row(Context $this$row, View... v) {
        Intrinsics.checkNotNullParameter($this$row, "<this>");
        Intrinsics.checkNotNullParameter(v, "v");
        LinearLayout $this$row_u24lambda_u244 = new LinearLayout($this$row);
        $this$row_u24lambda_u244.setOrientation(0);
        $this$row_u24lambda_u244.setGravity(16);
        for (View view : v) {
            $this$row_u24lambda_u244.addView(view);
        }
        return $this$row_u24lambda_u244;
    }

    public static final void gap(LinearLayout $this$gap, Context c, int dpv) {
        Intrinsics.checkNotNullParameter($this$gap, "<this>");
        Intrinsics.checkNotNullParameter(c, "c");
        $this$gap.addView(new View(c), new LinearLayout.LayoutParams(1, dp(c, dpv)));
    }

    public static /* synthetic */ void weight$default(View view, float f, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f = 1.0f;
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        weight(view, f, i);
    }

    public static final void weight(View $this$weight, float w, int leftDp) {
        Intrinsics.checkNotNullParameter($this$weight, "<this>");
        LinearLayout.LayoutParams it = new LinearLayout.LayoutParams(0, -2, w);
        Context context = $this$weight.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        it.leftMargin = dp(context, leftDp);
        $this$weight.setLayoutParams(it);
    }

    public static final Pair<String, String> fmtDistance(int m) {
        String valueOf;
        String str;
        if (m >= 1000) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            valueOf = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(m / 1000.0f)}, 1));
            Intrinsics.checkNotNullExpressionValue(valueOf, "format(...)");
            str = " km";
        } else {
            valueOf = String.valueOf(m);
            str = " m";
        }
        return TuplesKt.to(valueOf, str);
    }

    public static final String dirWords(HudDirection d) {
        Intrinsics.checkNotNullParameter(d, "d");
        switch (WhenMappings.$EnumSwitchMapping$0[d.ordinal()]) {
            case 1:
                return "Turn left";
            case 2:
                return "Turn right";
            case 3:
                return "Bear left";
            case 4:
                return "Bear right";
            case 5:
                return "Sharp left";
            case 6:
                return "Sharp right";
            case 7:
            case 8:
                return "U-turn";
            case 9:
                return "Continue straight";
            case 10:
                return "Arrive";
            case 11:
                return "Tunnel";
            case 12:
                return "Toll";
            default:
                return StringsKt.startsWith$default(d.name(), "ROUNDABOUT", false, 2, (Object) null) ? "Roundabout" : "Navigating";
        }
    }
}
