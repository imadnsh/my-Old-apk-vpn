.class public final Ld80;
.super Landroid/hardware/fingerprint/FingerprintManager$AuthenticationCallback;
.source "SourceFile"


# instance fields
.field public final synthetic a:Lsr2;


# direct methods
.method public constructor <init>(Lsr2;)V
    .locals 0

    iput-object p1, p0, Ld80;->a:Lsr2;

    invoke-direct {p0}, Landroid/hardware/fingerprint/FingerprintManager$AuthenticationCallback;-><init>()V

    return-void
.end method


# virtual methods
.method public final onAuthenticationError(ILjava/lang/CharSequence;)V
    .locals 1

    iget-object v0, p0, Ld80;->a:Lsr2;

    iget-object v0, v0, Lsr2;->b:Ljava/lang/Object;

    check-cast v0, LHS;

    iget-object v0, v0, LHS;->c:Ljava/lang/Object;

    check-cast v0, Lno;

    invoke-virtual {v0, p1, p2}, Lno;->a(ILjava/lang/CharSequence;)V

    return-void
.end method

.method public final onAuthenticationFailed()V
    .locals 2

    iget-object v0, p0, Ld80;->a:Lsr2;

    iget-object v0, v0, Lsr2;->b:Ljava/lang/Object;

    check-cast v0, LHS;

    iget-object v0, v0, LHS;->c:Ljava/lang/Object;

    check-cast v0, Lno;

    iget-object v0, v0, Lno;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lpo;

    iget-boolean v1, v1, Lpo;->k:Z

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lpo;

    iget-object v1, v0, Lpo;->r:Lu31;

    if-nez v1, :cond_0

    new-instance v1, Lu31;

    invoke-direct {v1}, LSP0;-><init>()V

    iput-object v1, v0, Lpo;->r:Lu31;

    :cond_0
    iget-object v0, v0, Lpo;->r:Lu31;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lpo;->f(Lu31;Ljava/lang/Object;)V

    :cond_1
    return-void
.end method

.method public final onAuthenticationHelp(ILjava/lang/CharSequence;)V
    .locals 1

    iget-object p1, p0, Ld80;->a:Lsr2;

    iget-object p1, p1, Lsr2;->b:Ljava/lang/Object;

    check-cast p1, LHS;

    iget-object p1, p1, LHS;->c:Ljava/lang/Object;

    check-cast p1, Lno;

    iget-object p1, p1, Lno;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lpo;

    iget-object v0, p1, Lpo;->q:Lu31;

    if-nez v0, :cond_0

    new-instance v0, Lu31;

    invoke-direct {v0}, LSP0;-><init>()V

    iput-object v0, p1, Lpo;->q:Lu31;

    :cond_0
    iget-object p1, p1, Lpo;->q:Lu31;

    invoke-static {p1, p2}, Lpo;->f(Lu31;Ljava/lang/Object;)V

    :cond_1
    return-void
.end method

.method public final onAuthenticationSucceeded(Landroid/hardware/fingerprint/FingerprintManager$AuthenticationResult;)V
    .locals 3

    invoke-virtual {p1}, Landroid/hardware/fingerprint/FingerprintManager$AuthenticationResult;->getCryptoObject()Landroid/hardware/fingerprint/FingerprintManager$CryptoObject;

    move-result-object p1

    const/4 v0, 0x0

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Landroid/hardware/fingerprint/FingerprintManager$CryptoObject;->getCipher()Ljavax/crypto/Cipher;

    move-result-object v1

    if-eqz v1, :cond_1

    new-instance v1, LjU;

    invoke-virtual {p1}, Landroid/hardware/fingerprint/FingerprintManager$CryptoObject;->getCipher()Ljavax/crypto/Cipher;

    move-result-object p1

    invoke-direct {v1, p1}, LjU;-><init>(Ljavax/crypto/Cipher;)V

    goto :goto_1

    :cond_1
    invoke-virtual {p1}, Landroid/hardware/fingerprint/FingerprintManager$CryptoObject;->getSignature()Ljava/security/Signature;

    move-result-object v1

    if-eqz v1, :cond_2

    new-instance v1, LjU;

    invoke-virtual {p1}, Landroid/hardware/fingerprint/FingerprintManager$CryptoObject;->getSignature()Ljava/security/Signature;

    move-result-object p1

    invoke-direct {v1, p1}, LjU;-><init>(Ljava/security/Signature;)V

    goto :goto_1

    :cond_2
    invoke-virtual {p1}, Landroid/hardware/fingerprint/FingerprintManager$CryptoObject;->getMac()Ljavax/crypto/Mac;

    move-result-object v1

    if-eqz v1, :cond_3

    new-instance v1, LjU;

    invoke-virtual {p1}, Landroid/hardware/fingerprint/FingerprintManager$CryptoObject;->getMac()Ljavax/crypto/Mac;

    move-result-object p1

    invoke-direct {v1, p1}, LjU;-><init>(Ljavax/crypto/Mac;)V

    goto :goto_1

    :cond_3
    :goto_0
    move-object v1, v0

    :goto_1
    iget-object p1, p0, Ld80;->a:Lsr2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-nez v1, :cond_4

    goto :goto_2

    :cond_4
    iget-object v2, v1, LjU;->c:Ljava/lang/Object;

    check-cast v2, Ljavax/crypto/Cipher;

    if-eqz v2, :cond_5

    new-instance v0, LTs;

    invoke-direct {v0, v2}, LTs;-><init>(Ljavax/crypto/Cipher;)V

    goto :goto_2

    :cond_5
    iget-object v2, v1, LjU;->b:Ljava/lang/Object;

    check-cast v2, Ljava/security/Signature;

    if-eqz v2, :cond_6

    new-instance v0, LTs;

    invoke-direct {v0, v2}, LTs;-><init>(Ljava/security/Signature;)V

    goto :goto_2

    :cond_6
    iget-object v1, v1, LjU;->d:Ljava/lang/Object;

    check-cast v1, Ljavax/crypto/Mac;

    if-eqz v1, :cond_7

    new-instance v0, LTs;

    invoke-direct {v0, v1}, LTs;-><init>(Ljavax/crypto/Mac;)V

    :cond_7
    :goto_2
    new-instance v1, Ljo;

    const/4 v2, 0x2

    invoke-direct {v1, v0, v2}, Ljo;-><init>(LTs;I)V

    iget-object p1, p1, Lsr2;->b:Ljava/lang/Object;

    check-cast p1, LHS;

    iget-object p1, p1, LHS;->c:Ljava/lang/Object;

    check-cast p1, Lno;

    invoke-virtual {p1, v1}, Lno;->b(Ljo;)V

    return-void
.end method
