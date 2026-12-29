.class public final LhC;
.super LOp;
.source "SourceFile"


# instance fields
.field public final d:LtB0;

.field public e:I


# direct methods
.method public constructor <init>(Ldm;LtB0;)V
    .locals 0

    invoke-direct {p0, p1}, LOp;-><init>(Ldm;)V

    iput-object p2, p0, LhC;->d:LtB0;

    return-void
.end method


# virtual methods
.method public final g()V
    .locals 2

    const/4 v0, 0x1

    iput-boolean v0, p0, LOp;->b:Z

    iget v1, p0, LhC;->e:I

    add-int/2addr v1, v0

    iput v1, p0, LhC;->e:I

    return-void
.end method

.method public final k()V
    .locals 3

    const/4 v0, 0x0

    iput-boolean v0, p0, LOp;->b:Z

    const-string v1, "\n"

    invoke-virtual {p0, v1}, LOp;->q(Ljava/lang/String;)V

    iget v1, p0, LhC;->e:I

    :goto_0
    if-ge v0, v1, :cond_0

    iget-object v2, p0, LhC;->d:LtB0;

    iget-object v2, v2, LtB0;->a:LEB0;

    iget-object v2, v2, LEB0;->f:Ljava/lang/String;

    invoke-virtual {p0, v2}, LOp;->q(Ljava/lang/String;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final l()V
    .locals 1

    iget-boolean v0, p0, LOp;->b:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    iput-boolean v0, p0, LOp;->b:Z

    return-void

    :cond_0
    invoke-virtual {p0}, LhC;->k()V

    return-void
.end method

.method public final w()V
    .locals 1

    const/16 v0, 0x20

    invoke-virtual {p0, v0}, LOp;->n(C)V

    return-void
.end method

.method public final y()V
    .locals 1

    iget v0, p0, LhC;->e:I

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, LhC;->e:I

    return-void
.end method
