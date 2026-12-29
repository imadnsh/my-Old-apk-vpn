.class public final Lcom/adapty/ui/internal/ui/element/TextProgressElement;
.super Lcom/adapty/ui/internal/ui/element/BaseTextElement;
.source "SourceFile"


# annotations
.annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/ui/element/TextProgressElement$Format;,
        Lcom/adapty/ui/internal/ui/element/TextProgressElement$FormatItem;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u001b\u0008\u0007\u0018\u00002\u00020\u0001:\u00029:Bg\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0008\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u0012\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J1\u0010!\u001a\u0008\u0012\u0004\u0012\u00020\u001c0 2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001a2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008!\u0010\"R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010#\u001a\u0004\u0008$\u0010%R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010&\u001a\u0004\u0008\'\u0010(R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010)\u001a\u0004\u0008*\u0010+R\u001a\u0010\u0008\u001a\u00020\u00068\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010)\u001a\u0004\u0008,\u0010+R\u001a\u0010\n\u001a\u00020\t8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\n\u0010-\u001a\u0004\u0008.\u0010/R\u001a\u0010\u000c\u001a\u00020\u000b8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000c\u00100\u001a\u0004\u00081\u00102R \u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000f\u00103\u001a\u0004\u00084\u00105R\u001a\u0010\u0011\u001a\u00020\u00108\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0011\u00106\u001a\u0004\u00087\u00108\u00a8\u0006;"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/TextProgressElement;",
        "Lcom/adapty/ui/internal/ui/element/BaseTextElement;",
        "Lcom/adapty/ui/internal/utils/OneWayBinding;",
        "value",
        "",
        "durationMillis",
        "",
        "min",
        "max",
        "",
        "skipAnimationOnOverflow",
        "Lcom/adapty/ui/internal/ui/attributes/Interpolator;",
        "interpolator",
        "",
        "Lcom/adapty/ui/internal/ui/element/Action;",
        "actions",
        "Lcom/adapty/ui/internal/ui/element/TextProgressElement$Format;",
        "format",
        "Lcom/adapty/ui/internal/ui/attributes/TextAlign;",
        "textAlign",
        "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
        "attributes",
        "Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "baseProps",
        "<init>",
        "(Lcom/adapty/ui/internal/utils/OneWayBinding;IFFZLcom/adapty/ui/internal/ui/attributes/Interpolator;Ljava/util/List;Lcom/adapty/ui/internal/ui/element/TextProgressElement$Format;Lcom/adapty/ui/internal/ui/attributes/TextAlign;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/ui/element/BaseProps;)V",
        "Lkotlin/Function1;",
        "Lcom/adapty/ui/internal/store/Message;",
        "LTi2;",
        "dispatch",
        "Lh11;",
        "modifier",
        "Lkotlin/Function0;",
        "toComposable",
        "(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;",
        "Lcom/adapty/ui/internal/utils/OneWayBinding;",
        "getValue$adapty_ui_release",
        "()Lcom/adapty/ui/internal/utils/OneWayBinding;",
        "I",
        "getDurationMillis$adapty_ui_release",
        "()I",
        "F",
        "getMin$adapty_ui_release",
        "()F",
        "getMax$adapty_ui_release",
        "Z",
        "getSkipAnimationOnOverflow$adapty_ui_release",
        "()Z",
        "Lcom/adapty/ui/internal/ui/attributes/Interpolator;",
        "getInterpolator$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/attributes/Interpolator;",
        "Ljava/util/List;",
        "getActions$adapty_ui_release",
        "()Ljava/util/List;",
        "Lcom/adapty/ui/internal/ui/element/TextProgressElement$Format;",
        "getFormat$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/element/TextProgressElement$Format;",
        "Format",
        "FormatItem",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I


# instance fields
.field private final actions:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation
.end field

.field private final durationMillis:I

.field private final format:Lcom/adapty/ui/internal/ui/element/TextProgressElement$Format;

.field private final interpolator:Lcom/adapty/ui/internal/ui/attributes/Interpolator;

.field private final max:F

.field private final min:F

.field private final skipAnimationOnOverflow:Z

.field private final value:Lcom/adapty/ui/internal/utils/OneWayBinding;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/utils/OneWayBinding;IFFZLcom/adapty/ui/internal/ui/attributes/Interpolator;Ljava/util/List;Lcom/adapty/ui/internal/ui/element/TextProgressElement$Format;Lcom/adapty/ui/internal/ui/attributes/TextAlign;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/ui/element/BaseProps;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/utils/OneWayBinding;",
            "IFFZ",
            "Lcom/adapty/ui/internal/ui/attributes/Interpolator;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;",
            "Lcom/adapty/ui/internal/ui/element/TextProgressElement$Format;",
            "Lcom/adapty/ui/internal/ui/attributes/TextAlign;",
            "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
            "Lcom/adapty/ui/internal/ui/element/BaseProps;",
            ")V"
        }
    .end annotation

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "interpolator"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "actions"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "format"

    invoke-static {p8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "textAlign"

    invoke-static {p9, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "attributes"

    invoke-static {p10, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "baseProps"

    invoke-static {p11, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p9, p10, p11}, Lcom/adapty/ui/internal/ui/element/BaseTextElement;-><init>(Lcom/adapty/ui/internal/ui/attributes/TextAlign;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/ui/element/BaseProps;)V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/TextProgressElement;->value:Lcom/adapty/ui/internal/utils/OneWayBinding;

    iput p2, p0, Lcom/adapty/ui/internal/ui/element/TextProgressElement;->durationMillis:I

    iput p3, p0, Lcom/adapty/ui/internal/ui/element/TextProgressElement;->min:F

    iput p4, p0, Lcom/adapty/ui/internal/ui/element/TextProgressElement;->max:F

    iput-boolean p5, p0, Lcom/adapty/ui/internal/ui/element/TextProgressElement;->skipAnimationOnOverflow:Z

    iput-object p6, p0, Lcom/adapty/ui/internal/ui/element/TextProgressElement;->interpolator:Lcom/adapty/ui/internal/ui/attributes/Interpolator;

    iput-object p7, p0, Lcom/adapty/ui/internal/ui/element/TextProgressElement;->actions:Ljava/util/List;

    iput-object p8, p0, Lcom/adapty/ui/internal/ui/element/TextProgressElement;->format:Lcom/adapty/ui/internal/ui/element/TextProgressElement$Format;

    return-void
.end method


# virtual methods
.method public final getActions$adapty_ui_release()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextProgressElement;->actions:Ljava/util/List;

    return-object v0
.end method

.method public final getDurationMillis$adapty_ui_release()I
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/element/TextProgressElement;->durationMillis:I

    return v0
.end method

.method public final getFormat$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/TextProgressElement$Format;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextProgressElement;->format:Lcom/adapty/ui/internal/ui/element/TextProgressElement$Format;

    return-object v0
.end method

.method public final getInterpolator$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Interpolator;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextProgressElement;->interpolator:Lcom/adapty/ui/internal/ui/attributes/Interpolator;

    return-object v0
.end method

.method public final getMax$adapty_ui_release()F
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/element/TextProgressElement;->max:F

    return v0
.end method

.method public final getMin$adapty_ui_release()F
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/element/TextProgressElement;->min:F

    return v0
.end method

.method public final getSkipAnimationOnOverflow$adapty_ui_release()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/internal/ui/element/TextProgressElement;->skipAnimationOnOverflow:Z

    return v0
.end method

.method public final getValue$adapty_ui_release()Lcom/adapty/ui/internal/utils/OneWayBinding;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/TextProgressElement;->value:Lcom/adapty/ui/internal/utils/OneWayBinding;

    return-object v0
.end method

.method public toComposable(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            ")",
            "Lkotlin/jvm/functions/Function2;"
        }
    .end annotation

    const-string v0, "dispatch"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "modifier"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/ui/internal/ui/element/TextProgressElement$toComposable$1;

    invoke-direct {v0, p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/TextProgressElement$toComposable$1;-><init>(Lcom/adapty/ui/internal/ui/element/TextProgressElement;Lkotlin/jvm/functions/Function1;Lh11;)V

    new-instance p1, LwB;

    const/4 p2, 0x1

    const v1, -0xd171cea

    invoke-direct {p1, v0, p2, v1}, LwB;-><init>(Ljava/lang/Object;ZI)V

    return-object p1
.end method
