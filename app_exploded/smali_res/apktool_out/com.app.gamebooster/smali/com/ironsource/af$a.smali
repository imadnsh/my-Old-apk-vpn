.class final synthetic Lcom/ironsource/af$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/Xc;
.implements LPe0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/af;-><init>(Lcom/ironsource/Xc;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
.end annotation


# static fields
.field public static final a:Lcom/ironsource/af$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/ironsource/af$a;

    invoke-direct {v0}, Lcom/ironsource/af$a;-><init>()V

    sput-object v0, Lcom/ironsource/af$a;->a:Lcom/ironsource/af$a;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Lcom/ironsource/Yc;)Lcom/ironsource/environment/NetworkStateReceiver;
    .locals 1

    new-instance v0, Lcom/ironsource/environment/NetworkStateReceiver;

    invoke-direct {v0, p1, p2}, Lcom/ironsource/environment/NetworkStateReceiver;-><init>(Landroid/content/Context;Lcom/ironsource/Yc;)V

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, Lcom/ironsource/Xc;

    if-eqz v0, :cond_0

    instance-of v0, p1, LPe0;

    if-eqz v0, :cond_0

    invoke-interface {p0}, LPe0;->getFunctionDelegate()LGe0;

    move-result-object v0

    check-cast p1, LPe0;

    invoke-interface {p1}, LPe0;->getFunctionDelegate()LGe0;

    move-result-object p1

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final getFunctionDelegate()LGe0;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LGe0;"
        }
    .end annotation

    new-instance v0, Lbf0;

    const-string v4, "<init>(Landroid/content/Context;Lcom/ironsource/environment/NetworkStateReceiverListener;)V"

    const/4 v5, 0x0

    const/4 v1, 0x2

    const-class v2, Lcom/ironsource/environment/NetworkStateReceiver;

    const-string v3, "<init>"

    invoke-direct/range {v0 .. v5}, Lbf0;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-object v0
.end method

.method public final hashCode()I
    .locals 1

    invoke-interface {p0}, LPe0;->getFunctionDelegate()LGe0;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method
