.class public final Lkk;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LHS;

.field public final synthetic h:Ljavax/crypto/Cipher;


# direct methods
.method public constructor <init>(LHS;Ljavax/crypto/Cipher;LyF;)V
    .locals 0

    iput-object p1, p0, Lkk;->g:LHS;

    iput-object p2, p0, Lkk;->h:Ljavax/crypto/Cipher;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, Lkk;

    iget-object v0, p0, Lkk;->g:LHS;

    iget-object v1, p0, Lkk;->h:Ljavax/crypto/Cipher;

    invoke-direct {p1, v0, v1, p2}, Lkk;-><init>(LHS;Ljavax/crypto/Cipher;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lkk;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lkk;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lkk;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lkk;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iput v2, p0, Lkk;->f:I

    new-instance p1, LaL1;

    invoke-static {p0}, Lbv2;->y(LyF;)LyF;

    move-result-object v1

    invoke-direct {p1, v1}, LaL1;-><init>(LyF;)V

    new-instance v1, LO5;

    iget-object v2, p0, Lkk;->g:LHS;

    iget-object v3, v2, LHS;->a:Ljava/lang/Object;

    check-cast v3, Landroidx/fragment/app/FragmentActivity;

    iget-object v4, v2, LHS;->b:Ljava/lang/Object;

    check-cast v4, Ljava/util/concurrent/Executor;

    new-instance v5, Llk;

    invoke-direct {v5, v2, p1}, Llk;-><init>(LHS;LaL1;)V

    invoke-direct {v1, v3, v4, v5}, LO5;-><init>(Landroidx/fragment/app/FragmentActivity;Ljava/util/concurrent/Executor;LK8;)V

    iget-object v2, v2, LHS;->c:Ljava/lang/Object;

    check-cast v2, Llo;

    new-instance v3, LTs;

    iget-object v4, p0, Lkk;->h:Ljavax/crypto/Cipher;

    invoke-direct {v3, v4}, LTs;-><init>(Ljavax/crypto/Cipher;)V

    if-eqz v2, :cond_8

    iget v4, v2, Llo;->f:I

    if-eqz v4, :cond_2

    goto :goto_0

    :cond_2
    const/16 v4, 0xf

    :goto_0
    and-int/lit16 v5, v4, 0xff

    const/16 v6, 0xff

    if-eq v5, v6, :cond_7

    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v6, 0x1e

    if-ge v5, v6, :cond_4

    invoke-static {v4}, LFB1;->m0(I)Z

    move-result v4

    if-nez v4, :cond_3

    goto :goto_1

    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Crypto-based authentication is not supported for device credential prior to API 30."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    :goto_1
    invoke-virtual {v1, v2, v3}, LO5;->k(Llo;LTs;)V

    invoke-virtual {p1}, LaL1;->b()Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    return-object v0

    :cond_5
    :goto_2
    check-cast p1, Ljo;

    if-eqz p1, :cond_6

    return-object p1

    :cond_6
    new-instance p1, Lexpo/modules/securestore/AuthenticationException;

    const-string v0, "Couldn\'t get the authentication result"

    invoke-direct {p1, v0}, Lexpo/modules/securestore/AuthenticationException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_7
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Crypto-based authentication is not supported for Class 2 (Weak) biometrics."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_8
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "PromptInfo cannot be null."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
