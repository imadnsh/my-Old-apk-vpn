.class public final Lo;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Ljava/lang/String;

.field public g:Ljavax/crypto/spec/GCMParameterSpec;

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:LyV0;

.field public j:I


# direct methods
.method public constructor <init>(LyV0;LAF;)V
    .locals 0

    iput-object p1, p0, Lo;->i:LyV0;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iput-object p1, p0, Lo;->h:Ljava/lang/Object;

    iget p1, p0, Lo;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lo;->j:I

    const/4 v4, 0x0

    const/4 v5, 0x0

    iget-object v0, p0, Lo;->i:LyV0;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v6, p0

    invoke-virtual/range {v0 .. v6}, LyV0;->h(Ljava/lang/String;Ljava/security/KeyStore$SecretKeyEntry;ZLjava/lang/String;LiV1;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
