.class public final Lx00;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LpQ1;
.implements LLX;


# static fields
.field public static final a:Lx00;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lx00;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lx00;->a:Lx00;

    return-void
.end method


# virtual methods
.method public final bridge synthetic a(I)LpQ1;
    .locals 0

    sget-object p1, Lx00;->a:Lx00;

    return-object p1
.end method

.method public final bridge synthetic b(I)LpQ1;
    .locals 0

    sget-object p1, Lx00;->a:Lx00;

    return-object p1
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 1

    sget-object v0, Lq00;->a:Lq00;

    return-object v0
.end method
