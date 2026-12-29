.class public final LiR1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LVg;

.field public g:Landroid/content/Context;

.field public h:Lkotlin/jvm/functions/Function1;

.field public i:Ler;

.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:LVg;

.field public l:I


# direct methods
.method public constructor <init>(LVg;LAF;)V
    .locals 0

    iput-object p1, p0, LiR1;->k:LVg;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LiR1;->j:Ljava/lang/Object;

    iget p1, p0, LiR1;->l:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LiR1;->l:I

    iget-object p1, p0, LiR1;->k:LVg;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, v0, p0}, LVg;->d(Landroid/content/Context;Lc3;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
