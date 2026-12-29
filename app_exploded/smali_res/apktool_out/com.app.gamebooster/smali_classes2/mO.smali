.class public final LmO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements La90;


# instance fields
.field public a:LkM;

.field public final b:LdU;


# direct methods
.method public constructor <init>(LkM;)V
    .locals 1

    sget-object v0, LRN1;->c:LdU;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LmO;->a:LkM;

    iput-object v0, p0, LmO;->b:LdU;

    return-void
.end method


# virtual methods
.method public final performFling(LFN1;FLyF;)Ljava/lang/Object;
    .locals 2

    new-instance v0, LlO;

    const/4 v1, 0x0

    invoke-direct {v0, p2, p0, p1, v1}, LlO;-><init>(FLmO;LFN1;LyF;)V

    iget-object p1, p0, LmO;->b:LdU;

    invoke-static {p1, v0, p3}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
