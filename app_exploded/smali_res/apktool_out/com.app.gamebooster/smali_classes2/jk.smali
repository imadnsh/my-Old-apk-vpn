.class public final Ljk;
.super LAF;
.source "SourceFile"


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LiV1;

.field public h:I


# direct methods
.method public constructor <init>(LiV1;LAF;)V
    .locals 0

    iput-object p1, p0, Ljk;->g:LiV1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Ljk;->f:Ljava/lang/Object;

    iget p1, p0, Ljk;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Ljk;->h:I

    iget-object p1, p0, Ljk;->g:LiV1;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, v0, p0}, LiV1;->n(Ljavax/crypto/Cipher;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
