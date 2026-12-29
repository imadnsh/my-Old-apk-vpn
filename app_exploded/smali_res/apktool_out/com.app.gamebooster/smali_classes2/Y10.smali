.class public final LY10;
.super LKD;
.source "SourceFile"


# instance fields
.field public final b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    sget-object v0, LTi2;->a:LTi2;

    invoke-direct {p0, v0}, LKD;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, LY10;->b:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a(Ls11;)LtI0;
    .locals 1

    const-string v0, "module"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, LW10;->t:LW10;

    iget-object v0, p0, LY10;->b:Ljava/lang/String;

    filled-new-array {v0}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, LX10;->c(LW10;[Ljava/lang/String;)LT10;

    move-result-object p1

    return-object p1
.end method

.method public final b()Ljava/lang/Object;
    .locals 1

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LY10;->b:Ljava/lang/String;

    return-object v0
.end method
