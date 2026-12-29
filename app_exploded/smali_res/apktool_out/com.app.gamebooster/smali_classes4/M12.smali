.class public abstract LM12;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LKV;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const/16 v0, 0x28

    int-to-float v0, v0

    const/16 v1, 0xa

    int-to-float v1, v1

    new-instance v2, LKV;

    invoke-direct {v2, v1, v0, v1, v0}, LKV;-><init>(FFFF)V

    sput-object v2, LM12;->a:LKV;

    return-void
.end method

.method public static final a(ZZLte0;)Lh11;
    .locals 1

    sget-object v0, Le11;->a:Le11;

    if-eqz p0, :cond_1

    sget-boolean p0, LP12;->a:Z

    if-eqz p0, :cond_1

    if-eqz p1, :cond_0

    new-instance v0, LQ12;

    sget-object p0, LM12;->a:LKV;

    invoke-direct {v0, p0}, LQ12;-><init>(LKV;)V

    :cond_0
    new-instance p0, LL12;

    invoke-direct {p0, p2}, LL12;-><init>(Lte0;)V

    invoke-interface {v0, p0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0

    :cond_1
    return-object v0
.end method
