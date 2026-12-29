.class public final LQO1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Ljava/lang/String;

.field public g:Lexpo/modules/securestore/SecureStoreOptions;

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:LSO1;

.field public j:I


# direct methods
.method public constructor <init>(LSO1;LAF;)V
    .locals 0

    iput-object p1, p0, LQO1;->i:LSO1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LQO1;->h:Ljava/lang/Object;

    iget p1, p0, LQO1;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LQO1;->j:I

    iget-object p1, p0, LQO1;->i:LSO1;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, v0, v0, p0}, LSO1;->l(Ljava/lang/String;Landroid/content/SharedPreferences;Lexpo/modules/securestore/SecureStoreOptions;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
