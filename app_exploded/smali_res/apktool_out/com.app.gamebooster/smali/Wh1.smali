.class public final synthetic LWh1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:J

.field public final synthetic c:Lh11;

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;JLh11;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LWh1;->a:Ljava/util/List;

    iput-wide p2, p0, LWh1;->b:J

    iput-object p4, p0, LWh1;->c:Lh11;

    iput p5, p0, LWh1;->d:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    move-object v4, p1

    check-cast v4, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LWh1;->d:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v5

    iget-object v0, p0, LWh1;->a:Ljava/util/List;

    iget-wide v1, p0, LWh1;->b:J

    iget-object v3, p0, LWh1;->c:Lh11;

    invoke-static/range {v0 .. v5}, La61;->a(Ljava/util/List;JLh11;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
