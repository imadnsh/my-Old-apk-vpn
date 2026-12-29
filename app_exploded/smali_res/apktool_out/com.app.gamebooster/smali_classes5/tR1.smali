.class public final LtR1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LvR1;

.field public g:Ljava/lang/String;

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:LvR1;

.field public j:I


# direct methods
.method public constructor <init>(LvR1;LAF;)V
    .locals 0

    iput-object p1, p0, LtR1;->i:LvR1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LtR1;->h:Ljava/lang/Object;

    iget p1, p0, LtR1;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LtR1;->j:I

    iget-object p1, p0, LtR1;->i:LvR1;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, v0, p0}, LvR1;->a(Landroid/content/Context;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
