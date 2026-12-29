.class public final LVJ;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Ljava/lang/Object;

.field public g:Ljava/lang/Object;

.field public h:Ljava/lang/Object;

.field public i:LYE1;

.field public j:LAK;

.field public synthetic k:Ljava/lang/Object;

.field public final synthetic l:LWJ;

.field public m:I


# direct methods
.method public constructor <init>(LWJ;LAF;)V
    .locals 0

    iput-object p1, p0, LVJ;->l:LWJ;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LVJ;->k:Ljava/lang/Object;

    iget p1, p0, LVJ;->m:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LVJ;->m:I

    iget-object p1, p0, LVJ;->l:LWJ;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LWJ;->a(LFJ;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
