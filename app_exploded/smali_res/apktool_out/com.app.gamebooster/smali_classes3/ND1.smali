.class public final LND1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:LLC;

.field public b:I

.field public c:LP7;

.field public d:Lkotlin/jvm/functions/Function2;

.field public e:I

.field public f:LA31;

.field public g:LO31;


# direct methods
.method public constructor <init>(LLC;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LND1;->a:LLC;

    return-void
.end method

.method public static a(LrR;LO31;)Z
    .locals 2

    const-string v0, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>"

    invoke-static {p0, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LrR;->c:LbX1;

    if-nez v0, :cond_0

    sget-object v0, LU81;->l:LU81;

    :cond_0
    invoke-virtual {p0}, LrR;->i()LqR;

    move-result-object v1

    iget-object v1, v1, LqR;->f:Ljava/lang/Object;

    invoke-virtual {p1, p0}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    invoke-interface {v0, v1, p0}, LbX1;->l(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    xor-int/lit8 p0, p0, 0x1

    return p0
.end method


# virtual methods
.method public final b()Z
    .locals 2

    iget-object v0, p0, LND1;->a:LLC;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-object v0, p0, LND1;->c:LP7;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LP7;->a()Z

    move-result v0

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    if-eqz v0, :cond_1

    const/4 v0, 0x1

    return v0

    :cond_1
    return v1
.end method

.method public final c(Ljava/lang/Object;)Llz0;
    .locals 1

    iget-object v0, p0, LND1;->a:LLC;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p0, p1}, LLC;->r(LND1;Ljava/lang/Object;)Llz0;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    return-object p1

    :cond_1
    :goto_0
    sget-object p1, Llz0;->a:Llz0;

    return-object p1
.end method

.method public final d()V
    .locals 2

    iget-object v0, p0, LND1;->a:LLC;

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    iput-boolean v1, v0, LLC;->o:Z

    iget-object v0, v0, LLC;->t:LOw2;

    invoke-virtual {v0}, LOw2;->j()V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, LND1;->a:LLC;

    iput-object v0, p0, LND1;->f:LA31;

    iput-object v0, p0, LND1;->g:LO31;

    iput-object v0, p0, LND1;->d:Lkotlin/jvm/functions/Function2;

    return-void
.end method

.method public final e(Z)V
    .locals 1

    iget v0, p0, LND1;->b:I

    if-eqz p1, :cond_0

    or-int/lit8 p1, v0, 0x20

    goto :goto_0

    :cond_0
    and-int/lit8 p1, v0, -0x21

    :goto_0
    iput p1, p0, LND1;->b:I

    return-void
.end method
