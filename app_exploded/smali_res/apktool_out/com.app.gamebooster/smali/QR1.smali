.class public final LQR1;
.super Lr0;
.source "SourceFile"

# interfaces
.implements LMG;


# instance fields
.field public final synthetic a:LOb2;

.field public final synthetic b:LVg;

.field public final synthetic c:Landroid/content/Context;


# direct methods
.method public constructor <init>(LOb2;LVg;Landroid/content/Context;)V
    .locals 0

    iput-object p1, p0, LQR1;->a:LOb2;

    iput-object p2, p0, LQR1;->b:LVg;

    iput-object p3, p0, LQR1;->c:Landroid/content/Context;

    sget-object p1, LLG;->a:LLG;

    invoke-direct {p0, p1}, Lr0;-><init>(LGG;)V

    return-void
.end method


# virtual methods
.method public final handleException(LHG;Ljava/lang/Throwable;)V
    .locals 6

    new-instance v0, LXR1;

    iget-object v2, p0, LQR1;->c:Landroid/content/Context;

    const/4 v5, 0x0

    iget-object v1, p0, LQR1;->b:LVg;

    iget-object v4, p0, LQR1;->a:LOb2;

    move-object v3, p2

    invoke-direct/range {v0 .. v5}, LXR1;-><init>(LVg;Landroid/content/Context;Ljava/lang/Throwable;LOb2;LyF;)V

    const/4 p1, 0x3

    const/4 p2, 0x0

    invoke-static {v4, p2, p2, v0, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method
