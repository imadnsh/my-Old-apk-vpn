.class public final LRO1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Ljava/lang/String;

.field public g:Ljava/lang/String;

.field public h:Lexpo/modules/securestore/SecureStoreOptions;

.field public i:Ljava/lang/String;

.field public j:Landroid/content/SharedPreferences;

.field public k:Z

.field public synthetic l:Ljava/lang/Object;

.field public final synthetic m:LSO1;

.field public n:I


# direct methods
.method public constructor <init>(LSO1;LAF;)V
    .locals 0

    iput-object p1, p0, LRO1;->m:LSO1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iput-object p1, p0, LRO1;->l:Ljava/lang/Object;

    iget p1, p0, LRO1;->n:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LRO1;->n:I

    const/4 v3, 0x0

    const/4 v4, 0x0

    iget-object v0, p0, LRO1;->m:LSO1;

    const/4 v1, 0x0

    const/4 v2, 0x0

    move-object v5, p0

    invoke-virtual/range {v0 .. v5}, LSO1;->o(Ljava/lang/String;Ljava/lang/String;Lexpo/modules/securestore/SecureStoreOptions;ZLAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
