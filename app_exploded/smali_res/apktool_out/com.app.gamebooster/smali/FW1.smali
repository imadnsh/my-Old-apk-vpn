.class public final LFW1;
.super LAF;
.source "SourceFile"


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LGW1;

.field public h:I


# direct methods
.method public constructor <init>(LGW1;LAF;)V
    .locals 0

    iput-object p1, p0, LFW1;->g:LGW1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iput-object p1, p0, LFW1;->f:Ljava/lang/Object;

    iget p1, p0, LFW1;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LFW1;->h:I

    const/4 v3, 0x0

    const/4 v4, 0x0

    iget-object v0, p0, LFW1;->g:LGW1;

    const/4 v1, 0x0

    const/4 v2, 0x0

    move-object v5, p0

    invoke-static/range {v0 .. v5}, LGW1;->a(LGW1;LFN1;FFLCW1;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
