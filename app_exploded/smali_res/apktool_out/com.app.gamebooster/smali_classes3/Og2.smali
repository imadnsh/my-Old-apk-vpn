.class public abstract LOg2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LNg2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LNg2;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LOg2;->a:LNg2;

    return-void
.end method


# virtual methods
.method public a()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public b()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public c(LUd;)LUd;
    .locals 1

    const-string v0, "annotations"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method

.method public abstract d(LtI0;)LIg2;
.end method

.method public e()Z
    .locals 1

    instance-of v0, p0, LNg2;

    return v0
.end method

.method public f(LtI0;LRl2;)LtI0;
    .locals 1

    const-string v0, "topLevelType"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "position"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method
