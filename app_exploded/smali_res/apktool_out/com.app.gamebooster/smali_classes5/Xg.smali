.class public final LXg;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lkotlin/jvm/functions/Function2;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LYg;

.field public i:I


# direct methods
.method public constructor <init>(LYg;LAF;)V
    .locals 0

    iput-object p1, p0, LXg;->h:LYg;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LXg;->g:Ljava/lang/Object;

    iget p1, p0, LXg;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LXg;->i:I

    iget-object p1, p0, LXg;->h:LYg;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LYg;->a(Lkotlin/jvm/functions/Function2;LAF;)V

    sget-object p1, LTG;->a:LTG;

    return-object p1
.end method
