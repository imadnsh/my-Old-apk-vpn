.class public final LUg;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LPg;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LVg;

.field public i:I


# direct methods
.method public constructor <init>(LVg;LAF;)V
    .locals 0

    iput-object p1, p0, LUg;->h:LVg;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LUg;->g:Ljava/lang/Object;

    iget p1, p0, LUg;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LUg;->i:I

    iget-object p1, p0, LUg;->h:LVg;

    invoke-virtual {p1, p0}, LVg;->f(LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
