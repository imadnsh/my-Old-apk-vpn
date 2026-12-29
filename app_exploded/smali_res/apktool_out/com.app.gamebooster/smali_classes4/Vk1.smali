.class public final LVk1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LXk1;

.field public g:LZ31;

.field public h:LP32;

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:LXk1;

.field public k:I


# direct methods
.method public constructor <init>(LXk1;LAF;)V
    .locals 0

    iput-object p1, p0, LVk1;->j:LXk1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LVk1;->i:Ljava/lang/Object;

    iget p1, p0, LVk1;->k:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LVk1;->k:I

    iget-object p1, p0, LVk1;->j:LXk1;

    const/4 v0, 0x0

    invoke-static {p1, v0, v0, p0}, LXk1;->s(LXk1;LZ31;Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
