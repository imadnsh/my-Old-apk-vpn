.class public final LPG0;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Ljava/lang/String;

.field public g:LFw;

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:Lcom/oblador/keychain/KeychainModule;

.field public j:I


# direct methods
.method public constructor <init>(Lcom/oblador/keychain/KeychainModule;LyF;)V
    .locals 0

    iput-object p1, p0, LPG0;->i:Lcom/oblador/keychain/KeychainModule;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iput-object p1, p0, LPG0;->h:Ljava/lang/Object;

    iget p1, p0, LPG0;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LPG0;->j:I

    const/4 v4, 0x0

    const/4 v5, 0x0

    iget-object v0, p0, LPG0;->i:Lcom/oblador/keychain/KeychainModule;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v6, p0

    invoke-static/range {v0 .. v6}, Lcom/oblador/keychain/KeychainModule;->access$migrateCipherStorage(Lcom/oblador/keychain/KeychainModule;Ljava/lang/String;LFw;LFw;LDw;Llo;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
