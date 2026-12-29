.class final Lcom/adapty/internal/di/Dependencies$init$3;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/di/Dependencies;->init$adapty_release(Landroid/content/Context;Lcom/adapty/models/AdaptyConfig;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lte0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0010\u0004\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LTi0;",
        "kotlin.jvm.PlatformType",
        "invoke",
        "()LTi0;",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# static fields
.field public static final INSTANCE:Lcom/adapty/internal/di/Dependencies$init$3;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/adapty/internal/di/Dependencies$init$3;

    invoke-direct {v0}, Lcom/adapty/internal/di/Dependencies$init$3;-><init>()V

    sput-object v0, Lcom/adapty/internal/di/Dependencies$init$3;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$3;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()LTi0;
    .locals 2

    .line 2
    new-instance v0, LUi0;

    invoke-direct {v0}, LUi0;-><init>()V

    .line 3
    sget-object v1, LG60;->b:LD60;

    .line 4
    iput-object v1, v0, LUi0;->c:LH60;

    .line 5
    invoke-virtual {v0}, LUi0;->a()LTi0;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/internal/di/Dependencies$init$3;->invoke()LTi0;

    move-result-object v0

    return-object v0
.end method
