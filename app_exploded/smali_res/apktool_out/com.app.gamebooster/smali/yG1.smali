.class public final LyG1;
.super Lr0;
.source "SourceFile"

# interfaces
.implements LMG;


# instance fields
.field public final synthetic a:LJC;

.field public final synthetic b:LzG1;


# direct methods
.method public constructor <init>(LJC;LzG1;)V
    .locals 0

    iput-object p1, p0, LyG1;->a:LJC;

    iput-object p2, p0, LyG1;->b:LzG1;

    sget-object p1, LLG;->a:LLG;

    invoke-direct {p0, p1}, Lr0;-><init>(LGG;)V

    return-void
.end method


# virtual methods
.method public final handleException(LHG;Ljava/lang/Throwable;)V
    .locals 4

    new-instance v0, LV9;

    const/16 v1, 0x8

    iget-object v2, p0, LyG1;->a:LJC;

    iget-object v3, p0, LyG1;->b:LzG1;

    invoke-direct {v0, v1, v2, v3}, LV9;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {p2, v0}, Lth0;->a0(Ljava/lang/Throwable;Lte0;)Z

    sget-object v0, LLG;->a:LLG;

    iget-object v1, v3, LzG1;->a:LHG;

    invoke-interface {v1, v0}, LHG;->get(LGG;)LFG;

    move-result-object v0

    check-cast v0, LMG;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1, p2}, LMG;->handleException(LHG;Ljava/lang/Throwable;)V

    return-void

    :cond_0
    throw p2
.end method
