.class public final Lcom/adapty/ui/internal/ui/element/LinearProgressElement;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/internal/ui/element/UIElement;


# annotations
.annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\'\u0008\u0007\u0018\u00002\u00020\u0001:\u0001IBy\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u000c\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\r\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u000c\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ1\u0010$\u001a\u0008\u0012\u0004\u0012\u00020\u001f0#2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d2\u0006\u0010\"\u001a\u00020!H\u0016\u00a2\u0006\u0004\u0008$\u0010%R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010&\u001a\u0004\u0008\'\u0010(R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010)\u001a\u0004\u0008*\u0010+R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010,\u001a\u0004\u0008-\u0010.R\u001a\u0010\t\u001a\u00020\u00088\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\t\u0010/\u001a\u0004\u00080\u00101R\u001a\u0010\u000b\u001a\u00020\n8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000b\u00102\u001a\u0004\u00083\u00104R\u001a\u0010\u000c\u001a\u00020\n8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000c\u00102\u001a\u0004\u00085\u00104R\u001a\u0010\u000e\u001a\u00020\r8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000e\u00106\u001a\u0004\u00087\u00108R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0010\u00109\u001a\u0004\u0008:\u0010;R\u001a\u0010\u0012\u001a\u00020\u00118\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010<\u001a\u0004\u0008=\u0010>R\u001a\u0010\u0013\u001a\u00020\r8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0013\u00106\u001a\u0004\u0008?\u00108R\u001a\u0010\u0015\u001a\u00020\u00148\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010@\u001a\u0004\u0008A\u0010BR \u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\u00170\u00168\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010C\u001a\u0004\u0008D\u0010ER\u001a\u0010\u001a\u001a\u00020\u00198\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010F\u001a\u0004\u0008G\u0010H\u00a8\u0006J"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/LinearProgressElement;",
        "Lcom/adapty/ui/internal/ui/element/UIElement;",
        "Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation;",
        "orientation",
        "Lcom/adapty/ui/internal/utils/VisualValue;",
        "assetId",
        "Lcom/adapty/ui/internal/utils/OneWayBinding;",
        "value",
        "",
        "durationMillis",
        "",
        "min",
        "max",
        "",
        "skipAnimationOnOverflow",
        "Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;",
        "cornerRadius",
        "Lcom/adapty/ui/internal/ui/attributes/AspectRatio;",
        "imageAspect",
        "clip",
        "Lcom/adapty/ui/internal/ui/attributes/Interpolator;",
        "interpolator",
        "",
        "Lcom/adapty/ui/internal/ui/element/Action;",
        "actions",
        "Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "baseProps",
        "<init>",
        "(Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/OneWayBinding;IFFZLcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;Lcom/adapty/ui/internal/ui/attributes/AspectRatio;ZLcom/adapty/ui/internal/ui/attributes/Interpolator;Ljava/util/List;Lcom/adapty/ui/internal/ui/element/BaseProps;)V",
        "Lkotlin/Function1;",
        "Lcom/adapty/ui/internal/store/Message;",
        "LTi2;",
        "dispatch",
        "Lh11;",
        "modifier",
        "Lkotlin/Function0;",
        "toComposable",
        "(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;",
        "Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation;",
        "getOrientation$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation;",
        "Lcom/adapty/ui/internal/utils/VisualValue;",
        "getAssetId$adapty_ui_release",
        "()Lcom/adapty/ui/internal/utils/VisualValue;",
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
        "Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;",
        "getCornerRadius$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;",
        "Lcom/adapty/ui/internal/ui/attributes/AspectRatio;",
        "getImageAspect$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/attributes/AspectRatio;",
        "getClip$adapty_ui_release",
        "Lcom/adapty/ui/internal/ui/attributes/Interpolator;",
        "getInterpolator$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/attributes/Interpolator;",
        "Ljava/util/List;",
        "getActions$adapty_ui_release",
        "()Ljava/util/List;",
        "Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "getBaseProps",
        "()Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "Orientation",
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

.field private final assetId:Lcom/adapty/ui/internal/utils/VisualValue;

.field private final baseProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

.field private final clip:Z

.field private final cornerRadius:Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;

.field private final durationMillis:I

.field private final imageAspect:Lcom/adapty/ui/internal/ui/attributes/AspectRatio;

.field private final interpolator:Lcom/adapty/ui/internal/ui/attributes/Interpolator;

.field private final max:F

.field private final min:F

.field private final orientation:Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation;

.field private final skipAnimationOnOverflow:Z

.field private final value:Lcom/adapty/ui/internal/utils/OneWayBinding;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/OneWayBinding;IFFZLcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;Lcom/adapty/ui/internal/ui/attributes/AspectRatio;ZLcom/adapty/ui/internal/ui/attributes/Interpolator;Ljava/util/List;Lcom/adapty/ui/internal/ui/element/BaseProps;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation;",
            "Lcom/adapty/ui/internal/utils/VisualValue;",
            "Lcom/adapty/ui/internal/utils/OneWayBinding;",
            "IFFZ",
            "Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;",
            "Lcom/adapty/ui/internal/ui/attributes/AspectRatio;",
            "Z",
            "Lcom/adapty/ui/internal/ui/attributes/Interpolator;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;",
            "Lcom/adapty/ui/internal/ui/element/BaseProps;",
            ")V"
        }
    .end annotation

    const-string v0, "orientation"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "assetId"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "imageAspect"

    invoke-static {p9, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "interpolator"

    invoke-static {p11, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "actions"

    invoke-static {p12, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "baseProps"

    invoke-static {p13, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->orientation:Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->assetId:Lcom/adapty/ui/internal/utils/VisualValue;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->value:Lcom/adapty/ui/internal/utils/OneWayBinding;

    iput p4, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->durationMillis:I

    iput p5, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->min:F

    iput p6, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->max:F

    iput-boolean p7, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->skipAnimationOnOverflow:Z

    iput-object p8, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->cornerRadius:Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;

    iput-object p9, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->imageAspect:Lcom/adapty/ui/internal/ui/attributes/AspectRatio;

    iput-boolean p10, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->clip:Z

    iput-object p11, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->interpolator:Lcom/adapty/ui/internal/ui/attributes/Interpolator;

    iput-object p12, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->actions:Ljava/util/List;

    iput-object p13, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->baseProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

    return-void
.end method


# virtual methods
.method public anyLayoutVariant(Lkotlin/jvm/functions/Function1;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            ")Z"
        }
    .end annotation

    invoke-static {p0, p1}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->anyLayoutVariant(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;)Z

    move-result p1

    return p1
.end method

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

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->actions:Ljava/util/List;

    return-object v0
.end method

.method public final getAssetId$adapty_ui_release()Lcom/adapty/ui/internal/utils/VisualValue;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->assetId:Lcom/adapty/ui/internal/utils/VisualValue;

    return-object v0
.end method

.method public getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->baseProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

    return-object v0
.end method

.method public final getClip$adapty_ui_release()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->clip:Z

    return v0
.end method

.method public final getCornerRadius$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->cornerRadius:Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;

    return-object v0
.end method

.method public final getDurationMillis$adapty_ui_release()I
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->durationMillis:I

    return v0
.end method

.method public final getImageAspect$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/AspectRatio;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->imageAspect:Lcom/adapty/ui/internal/ui/attributes/AspectRatio;

    return-object v0
.end method

.method public final getInterpolator$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Interpolator;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->interpolator:Lcom/adapty/ui/internal/ui/attributes/Interpolator;

    return-object v0
.end method

.method public getLayoutRelevantProps()Lcom/adapty/ui/internal/ui/element/BaseProps;
    .locals 1

    invoke-static {p0}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->getLayoutRelevantProps(Lcom/adapty/ui/internal/ui/element/UIElement;)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v0

    return-object v0
.end method

.method public final getMax$adapty_ui_release()F
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->max:F

    return v0
.end method

.method public final getMin$adapty_ui_release()F
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->min:F

    return v0
.end method

.method public final getOrientation$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->orientation:Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation;

    return-object v0
.end method

.method public final getSkipAnimationOnOverflow$adapty_ui_release()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->skipAnimationOnOverflow:Z

    return v0
.end method

.method public final getValue$adapty_ui_release()Lcom/adapty/ui/internal/utils/OneWayBinding;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;->value:Lcom/adapty/ui/internal/utils/OneWayBinding;

    return-object v0
.end method

.method public layoutRelevantPropsResolved(LXB;I)Lcom/adapty/ui/internal/ui/element/BaseProps;
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->layoutRelevantPropsResolved(Lcom/adapty/ui/internal/ui/element/UIElement;LXB;I)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object p1

    return-object p1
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

    new-instance v0, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;

    invoke-direct {v0, p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$toComposable$1;-><init>(Lcom/adapty/ui/internal/ui/element/LinearProgressElement;Lkotlin/jvm/functions/Function1;Lh11;)V

    new-instance p1, LwB;

    const/4 p2, 0x1

    const v1, 0x78d08b56

    invoke-direct {p1, v0, p2, v1}, LwB;-><init>(Ljava/lang/Object;ZI)V

    return-object p1
.end method

.method public toComposableInColumn(LbA;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LbA;",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            ")",
            "Lkotlin/jvm/functions/Function2;"
        }
    .end annotation

    invoke-static {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->toComposableInColumn(Lcom/adapty/ui/internal/ui/element/UIElement;LbA;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;

    move-result-object p1

    return-object p1
.end method

.method public toComposableInRow(LkK1;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LkK1;",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            ")",
            "Lkotlin/jvm/functions/Function2;"
        }
    .end annotation

    invoke-static {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->toComposableInRow(Lcom/adapty/ui/internal/ui/element/UIElement;LkK1;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;

    move-result-object p1

    return-object p1
.end method
