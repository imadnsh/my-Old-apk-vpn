.class public final Lsj2;
.super LKG;
.source "SourceFile"


# static fields
.field public static final b:Lsj2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lsj2;

    invoke-direct {v0}, LKG;-><init>()V

    sput-object v0, Lsj2;->b:Lsj2;

    return-void
.end method


# virtual methods
.method public final g0(LHG;Ljava/lang/Runnable;)V
    .locals 2

    sget-object p1, LAP;->c:LAP;

    const/4 v0, 0x1

    iget-object p1, p1, LkM1;->b:LRG;

    const/4 v1, 0x0

    invoke-virtual {p1, p2, v0, v1}, LRG;->e(Ljava/lang/Runnable;ZZ)V

    return-void
.end method

.method public final h0(LHG;Ljava/lang/Runnable;)V
    .locals 1

    sget-object p1, LAP;->c:LAP;

    const/4 v0, 0x1

    iget-object p1, p1, LkM1;->b:LRG;

    invoke-virtual {p1, p2, v0, v0}, LRG;->e(Ljava/lang/Runnable;ZZ)V

    return-void
.end method

.method public final j0(I)LKG;
    .locals 1

    invoke-static {p1}, Lje0;->k(I)V

    sget v0, LC62;->d:I

    if-lt p1, v0, :cond_0

    return-object p0

    :cond_0
    invoke-super {p0, p1}, LKG;->j0(I)LKG;

    move-result-object p1

    return-object p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "Dispatchers.IO"

    return-object v0
.end method
