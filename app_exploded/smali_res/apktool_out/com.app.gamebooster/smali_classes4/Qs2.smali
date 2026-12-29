.class public final synthetic LQs2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:J

.field public final synthetic c:F

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;JFII)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LQs2;->a:Ljava/lang/String;

    iput-wide p2, p0, LQs2;->b:J

    iput p4, p0, LQs2;->c:F

    iput p6, p0, LQs2;->d:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    move-object v4, p1

    check-cast v4, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 p1, 0x1b1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v5

    iget-object v0, p0, LQs2;->a:Ljava/lang/String;

    iget-wide v1, p0, LQs2;->b:J

    iget v3, p0, LQs2;->c:F

    iget v6, p0, LQs2;->d:I

    invoke-static/range {v0 .. v6}, LRs2;->a(Ljava/lang/String;JFLXB;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
