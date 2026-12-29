.class public final LIi2;
.super LKG;
.source "SourceFile"


# static fields
.field public static final b:LIi2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LIi2;

    invoke-direct {v0}, LKG;-><init>()V

    sput-object v0, LIi2;->b:LIi2;

    return-void
.end method


# virtual methods
.method public final g0(LHG;Ljava/lang/Runnable;)V
    .locals 0

    sget-object p2, LXv2;->b:Le91;

    invoke-interface {p1, p2}, LHG;->get(LGG;)LFG;

    move-result-object p1

    check-cast p1, LXv2;

    if-eqz p1, :cond_0

    const/4 p2, 0x1

    iput-boolean p2, p1, LXv2;->a:Z

    return-void

    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls."

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "Dispatchers.Unconfined"

    return-object v0
.end method
