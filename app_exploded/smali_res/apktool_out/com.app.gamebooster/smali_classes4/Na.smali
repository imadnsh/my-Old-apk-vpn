.class public final synthetic LNa;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lwd1;

.field public final synthetic b:Z

.field public final synthetic c:LIH1;

.field public final synthetic d:Z

.field public final synthetic e:J

.field public final synthetic f:F

.field public final synthetic g:Lh11;

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(Lwd1;ZLIH1;ZJFLh11;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LNa;->a:Lwd1;

    iput-boolean p2, p0, LNa;->b:Z

    iput-object p3, p0, LNa;->c:LIH1;

    iput-boolean p4, p0, LNa;->d:Z

    iput-wide p5, p0, LNa;->e:J

    iput p7, p0, LNa;->f:F

    iput-object p8, p0, LNa;->g:Lh11;

    iput p9, p0, LNa;->h:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    move-object v8, p1

    check-cast v8, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LNa;->h:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v9

    iget-object v0, p0, LNa;->a:Lwd1;

    iget-boolean v1, p0, LNa;->b:Z

    iget-object v2, p0, LNa;->c:LIH1;

    iget-boolean v3, p0, LNa;->d:Z

    iget-wide v4, p0, LNa;->e:J

    iget v6, p0, LNa;->f:F

    iget-object v7, p0, LNa;->g:Lh11;

    invoke-static/range {v0 .. v9}, LCg2;->e(Lwd1;ZLIH1;ZJFLh11;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
