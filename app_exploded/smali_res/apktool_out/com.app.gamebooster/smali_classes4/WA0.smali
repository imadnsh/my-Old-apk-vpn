.class public final LWA0;
.super LO3;
.source "SourceFile"


# static fields
.field public static final d:LWA0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LWA0;

    const-string v1, "package"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LO3;-><init>(Ljava/lang/String;Z)V

    sput-object v0, LWA0;->d:LWA0;

    return-void
.end method


# virtual methods
.method public final a(LO3;)Ljava/lang/Integer;
    .locals 1

    const-string v0, "visibility"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-ne p0, p1, :cond_0

    const/4 p1, 0x0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :cond_0
    sget-object v0, LHp2;->a:LGV0;

    sget-object v0, LCp2;->d:LCp2;

    if-eq p1, v0, :cond_2

    sget-object v0, LDp2;->d:LDp2;

    if-ne p1, v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 p1, -0x1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :cond_2
    :goto_0
    const/4 p1, 0x1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1
.end method

.method public final d()Ljava/lang/String;
    .locals 1

    const-string v0, "public/*package*/"

    return-object v0
.end method

.method public final m()LO3;
    .locals 1

    sget-object v0, LEp2;->d:LEp2;

    return-object v0
.end method
