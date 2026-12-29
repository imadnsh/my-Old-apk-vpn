.class public final LQf0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Comparable;


# instance fields
.field public final a:I

.field public final b:LAu2;

.field public final c:Z


# direct methods
.method public constructor <init>(Lcy0;ILAu2;ZZ)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p2, p0, LQf0;->a:I

    iput-object p3, p0, LQf0;->b:LAu2;

    iput-boolean p4, p0, LQf0;->c:Z

    return-void
.end method


# virtual methods
.method public final compareTo(Ljava/lang/Object;)I
    .locals 1

    check-cast p1, LQf0;

    iget v0, p0, LQf0;->a:I

    iget p1, p1, LQf0;->a:I

    sub-int/2addr v0, p1

    return v0
.end method
