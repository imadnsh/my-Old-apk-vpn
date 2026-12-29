.class public final Lcom/adapty/ui/internal/ui/element/ComposableSingletons$ElementBaseKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSTANCE:Lcom/adapty/ui/internal/ui/element/ComposableSingletons$ElementBaseKt;

.field public static lambda-1:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2;"
        }
    .end annotation
.end field

.field public static lambda-2:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lcom/adapty/ui/internal/ui/element/ComposableSingletons$ElementBaseKt;

    invoke-direct {v0}, Lcom/adapty/ui/internal/ui/element/ComposableSingletons$ElementBaseKt;-><init>()V

    sput-object v0, Lcom/adapty/ui/internal/ui/element/ComposableSingletons$ElementBaseKt;->INSTANCE:Lcom/adapty/ui/internal/ui/element/ComposableSingletons$ElementBaseKt;

    sget-object v0, Lcom/adapty/ui/internal/ui/element/ComposableSingletons$ElementBaseKt$lambda-1$1;->INSTANCE:Lcom/adapty/ui/internal/ui/element/ComposableSingletons$ElementBaseKt$lambda-1$1;

    new-instance v1, LwB;

    const/4 v2, 0x0

    const v3, -0x233c02f9

    invoke-direct {v1, v0, v2, v3}, LwB;-><init>(Ljava/lang/Object;ZI)V

    sput-object v1, Lcom/adapty/ui/internal/ui/element/ComposableSingletons$ElementBaseKt;->lambda-1:Lkotlin/jvm/functions/Function2;

    sget-object v0, Lcom/adapty/ui/internal/ui/element/ComposableSingletons$ElementBaseKt$lambda-2$1;->INSTANCE:Lcom/adapty/ui/internal/ui/element/ComposableSingletons$ElementBaseKt$lambda-2$1;

    new-instance v1, LwB;

    const v3, -0x5d7a311f

    invoke-direct {v1, v0, v2, v3}, LwB;-><init>(Ljava/lang/Object;ZI)V

    sput-object v1, Lcom/adapty/ui/internal/ui/element/ComposableSingletons$ElementBaseKt;->lambda-2:Lkotlin/jvm/functions/Function2;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final getLambda-1$adapty_ui_release()Lkotlin/jvm/functions/Function2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function2;"
        }
    .end annotation

    sget-object v0, Lcom/adapty/ui/internal/ui/element/ComposableSingletons$ElementBaseKt;->lambda-1:Lkotlin/jvm/functions/Function2;

    return-object v0
.end method

.method public final getLambda-2$adapty_ui_release()Lkotlin/jvm/functions/Function2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function2;"
        }
    .end annotation

    sget-object v0, Lcom/adapty/ui/internal/ui/element/ComposableSingletons$ElementBaseKt;->lambda-2:Lkotlin/jvm/functions/Function2;

    return-object v0
.end method
