.class public final LBC0;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LPM;

.field public g:Ldm;

.field public h:Ljava/util/LinkedHashMap;

.field public i:Ljava/lang/String;

.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:Ldm;

.field public l:I


# direct methods
.method public constructor <init>(Ldm;Lkm;)V
    .locals 0

    iput-object p1, p0, LBC0;->k:Ldm;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LBC0;->j:Ljava/lang/Object;

    iget p1, p0, LBC0;->l:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LBC0;->l:I

    iget-object p1, p0, LBC0;->k:Ldm;

    const/4 v0, 0x0

    invoke-static {p1, v0, p0}, Ldm;->a(Ldm;LPM;Lkm;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
