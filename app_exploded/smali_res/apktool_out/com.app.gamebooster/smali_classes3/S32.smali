.class public abstract LS32;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LLp1;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LLp1;

    sget-object v1, Ls00;->a:Ls00;

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LLp1;-><init>(Ljava/util/List;LiV1;)V

    sput-object v0, LS32;->a:LLp1;

    return-void
.end method

.method public static final a(Lh11;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Lh11;
    .locals 3

    new-instance v0, LQ32;

    const/4 v1, 0x0

    const/4 v2, 0x6

    invoke-direct {v0, p1, v1, p2, v2}, LQ32;-><init>(Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;I)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method
