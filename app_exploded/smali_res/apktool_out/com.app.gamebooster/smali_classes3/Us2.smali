.class public final LUs2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LUs2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LUs2;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LUs2;->a:LUs2;

    return-void
.end method


# virtual methods
.method public final a(LNT;)LKJ0;
    .locals 0

    instance-of p1, p1, LKT;

    if-eqz p1, :cond_0

    sget-object p1, LKJ0;->e:LKJ0;

    return-object p1

    :cond_0
    sget-object p1, LKJ0;->c:LKJ0;

    return-object p1
.end method
