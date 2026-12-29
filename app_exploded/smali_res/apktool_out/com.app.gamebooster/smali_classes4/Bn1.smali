.class public final LBn1;
.super La2;
.source "SourceFile"

# interfaces
.implements LCn1;


# static fields
.field public static final d:LBn1;


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Ljava/lang/Object;

.field public final c:Ltn1;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LBn1;

    sget-object v1, LU81;->e:LU81;

    sget-object v2, Ltn1;->c:Ltn1;

    invoke-direct {v0, v1, v1, v2}, LBn1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ltn1;)V

    sput-object v0, LBn1;->d:LBn1;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ltn1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LBn1;->a:Ljava/lang/Object;

    iput-object p2, p0, LBn1;->b:Ljava/lang/Object;

    iput-object p3, p0, LBn1;->c:Ltn1;

    return-void
.end method


# virtual methods
.method public final contains(Ljava/lang/Object;)Z
    .locals 1

    iget-object v0, p0, LBn1;->c:Ltn1;

    invoke-virtual {v0, p1}, Ltn1;->containsKey(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final getSize()I
    .locals 1

    iget-object v0, p0, LBn1;->c:Ltn1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, v0, Ltn1;->b:I

    return v0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 3

    new-instance v0, LWf0;

    iget-object v1, p0, LBn1;->a:Ljava/lang/Object;

    iget-object v2, p0, LBn1;->c:Ltn1;

    invoke-direct {v0, v1, v2}, LWf0;-><init>(Ljava/lang/Object;Ljava/util/Map;)V

    return-object v0
.end method
